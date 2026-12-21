package vUK9P3.tRH2F4.cqs4C8;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseArray;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import vUK9P3.tRH2F4.cqs4C8.tesxu8.mTMJu0;
import vUK9P3.tRH2F4.cqs4C8.zQOAa7.mDSxG2;

/* JADX INFO: loaded from: classes.dex */
public class lzTRU6 extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {
    private static final int TEXT_BOLD_BOTH = 2;
    private static final int TEXT_BOLD_NONE = 0;
    private static final int TEXT_BOLD_WHEN_SELECT = 1;
    private int mBarColor;
    private int mBarStrokeColor;
    private float mBarStrokeWidth;
    private Context mContext;
    private kQiPk4 mCurrentP;
    private int mCurrentTab;
    private int mDividerColor;
    private float mDividerPadding;
    private Paint mDividerPaint;
    private float mDividerWidth;
    private mDSxG2 mFragmentChangeManager;
    private int mHeight;
    private long mIndicatorAnimDuration;
    private boolean mIndicatorAnimEnable;
    private boolean mIndicatorBounceEnable;
    private int mIndicatorColor;
    private float mIndicatorCornerRadius;
    private GradientDrawable mIndicatorDrawable;
    private float mIndicatorHeight;
    private float mIndicatorMarginBottom;
    private float mIndicatorMarginLeft;
    private float mIndicatorMarginRight;
    private float mIndicatorMarginTop;
    private Rect mIndicatorRect;
    private SparseArray<Boolean> mInitSetMap;
    private OvershootInterpolator mInterpolator;
    private boolean mIsFirstDraw;
    private kQiPk4 mLastP;
    private int mLastTab;
    private mTMJu0 mListener;
    private float[] mRadiusArr;
    private GradientDrawable mRectDrawable;
    private int mTabCount;
    private float mTabPadding;
    private boolean mTabSpaceEqual;
    private float mTabWidth;
    private LinearLayout mTabsContainer;
    private boolean mTextAllCaps;
    private int mTextBold;
    private Paint mTextPaint;
    private int mTextSelectColor;
    private int mTextUnselectColor;
    private float mTextsize;
    private String[] mTitles;
    private ValueAnimator mValueAnimator;

    class ezEzv0 implements TypeEvaluator<kQiPk4> {
        final /* synthetic */ lzTRU6 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ezEzv0(vUK9P3.tRH2F4.cqs4C8.lzTRU6 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.ezEzv0.<init>(vUK9P3.tRH2F4.cqs4C8.lzTRU6):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.animation.TypeEvaluator
        public /* bridge */ /* synthetic */ vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4 evaluate(float r2, vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4 r3, vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4 r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r3 = (vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4) r3
                vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r4 = (vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4) r4
                vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r2 = r1.evaluate2(r2, r3, r4)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.ezEzv0.evaluate(float, java.lang.Object, java.lang.Object):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        /* JADX INFO: renamed from: evaluate, reason: avoid collision after fix types in other method */
        public vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4 evaluate2(float r4, vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4 r5, vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4 r6) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                float r0 = r5.left
                float r1 = r6.left
                float r2 = r5.left
                float r1 = r1 - r2
                float r1 = r1 * r4
                float r0 = r0 + r1
                float r1 = r5.right
                float r6 = r6.right
                float r5 = r5.right
                float r6 = r6 - r5
                float r4 = r4 * r6
                float r1 = r1 + r4
                vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r4 = new vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4
                vUK9P3.tRH2F4.cqs4C8.lzTRU6 r5 = r3.this$0
                r4.<init>(r5)
                r4.left = r0
                r4.right = r1
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.ezEzv0.evaluate2(float, vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4, vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4):vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4");
        }
    }

    class kQiPk4 {
        public float left;
        public float right;
        final /* synthetic */ lzTRU6 this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        kQiPk4(vUK9P3.tRH2F4.cqs4C8.lzTRU6 r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4.<init>(vUK9P3.tRH2F4.cqs4C8.lzTRU6):void");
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
    public lzTRU6(android.content.Context r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public lzTRU6(android.content.Context r2, android.util.AttributeSet r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public lzTRU6(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.<init>(r3, r4, r5)
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r2.mIndicatorRect = r5
            android.graphics.drawable.GradientDrawable r5 = new android.graphics.drawable.GradientDrawable
            r5.<init>()
            r2.mIndicatorDrawable = r5
            android.graphics.drawable.GradientDrawable r5 = new android.graphics.drawable.GradientDrawable
            r5.<init>()
            r2.mRectDrawable = r5
            android.graphics.Paint r5 = new android.graphics.Paint
            r0 = 1
            r5.<init>(r0)
            r2.mDividerPaint = r5
            android.view.animation.OvershootInterpolator r5 = new android.view.animation.OvershootInterpolator
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            r5.<init>(r1)
            r2.mInterpolator = r5
            r5 = 8
            float[] r5 = new float[r5]
            r2.mRadiusArr = r5
            r2.mIsFirstDraw = r0
            android.graphics.Paint r5 = new android.graphics.Paint
            r5.<init>(r0)
            r2.mTextPaint = r5
            android.util.SparseArray r5 = new android.util.SparseArray
            r5.<init>()
            r2.mInitSetMap = r5
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r5 = new vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4
            r5.<init>(r2)
            r2.mCurrentP = r5
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r5 = new vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4
            r5.<init>(r2)
            r2.mLastP = r5
            r5 = 0
            r2.setWillNotDraw(r5)
            r2.setClipChildren(r5)
            r2.setClipToPadding(r5)
            r2.mContext = r3
            android.widget.LinearLayout r0 = new android.widget.LinearLayout
            r0.<init>(r3)
            r2.mTabsContainer = r0
            r2.addView(r0)
            r2.obtainAttributes(r3, r4)
            java.lang.String r0 = "nVH"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            java.lang.String r1 = "nVK"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            java.lang.String r0 = r4.getAttributeValue(r0, r1)
            java.lang.String r1 = "nVJ"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L89
            goto Lab
        L89:
            java.lang.String r1 = "nV4"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L96
            goto Lab
        L96:
            r0 = 16842997(0x10100f5, float:2.3694245E-38)
            int[] r0 = new int[]{r0}
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0)
            r4 = -2
            int r4 = r3.getDimensionPixelSize(r5, r4)
            r2.mHeight = r4
            r3.recycle()
        Lab:
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$ezEzv0 r3 = new vUK9P3.tRH2F4.cqs4C8.lzTRU6$ezEzv0
            r3.<init>(r2)
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r4 = r2.mLastP
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r5 = r2.mCurrentP
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
            android.animation.ValueAnimator r3 = android.animation.ValueAnimator.ofObject(r3, r4)
            r2.mValueAnimator = r3
            r3.addUpdateListener(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ int access$000(vUK9P3.tRH2F4.cqs4C8.lzTRU6 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r1 = r1.mCurrentTab
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.access$000(vUK9P3.tRH2F4.cqs4C8.lzTRU6):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static /* synthetic */ vUK9P3.tRH2F4.cqs4C8.tesxu8.mTMJu0 access$100(vUK9P3.tRH2F4.cqs4C8.lzTRU6 r1) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tRH2F4.cqs4C8.tesxu8.mTMJu0 r1 = r1.mListener
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.access$100(vUK9P3.tRH2F4.cqs4C8.lzTRU6):vUK9P3.tRH2F4.cqs4C8.tesxu8.mTMJu0");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void addTab(int r5, android.view.View r6) {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = vUK9P3.tRH2F4.cqs4C8.R.id.tv_tab_title
            android.view.View r0 = r6.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String[] r1 = r4.mTitles
            r1 = r1[r5]
            r0.setText(r1)
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$1 r0 = new vUK9P3.tRH2F4.cqs4C8.lzTRU6$1
            r0.<init>(r4)
            r6.setOnClickListener(r0)
            boolean r0 = r4.mTabSpaceEqual
            r1 = -1
            if (r0 == 0) goto L2a
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r2, r1, r3)
            goto L30
        L2a:
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r2 = -2
            r0.<init>(r2, r1)
        L30:
            float r2 = r4.mTabWidth
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L3f
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            float r2 = r4.mTabWidth
            int r2 = (int) r2
            r0.<init>(r2, r1)
        L3f:
            android.widget.LinearLayout r1 = r4.mTabsContainer
            r1.addView(r6, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.addTab(int, android.view.View):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void bFn2n0() {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int r2 = r5.mTabCount
            if (r1 >= r2) goto L5e
            android.widget.LinearLayout r2 = r5.mTabsContainer
            android.view.View r2 = r2.getChildAt(r1)
            float r3 = r5.mTabPadding
            int r4 = (int) r3
            int r3 = (int) r3
            r2.setPadding(r4, r0, r3, r0)
            int r3 = vUK9P3.tRH2F4.cqs4C8.R.id.tv_tab_title
            android.view.View r2 = r2.findViewById(r3)
            android.widget.TextView r2 = (android.widget.TextView) r2
            int r3 = r5.mCurrentTab
            if (r1 != r3) goto L27
            int r3 = r5.mTextSelectColor
            goto L29
        L27:
            int r3 = r5.mTextUnselectColor
        L29:
            r2.setTextColor(r3)
            float r3 = r5.mTextsize
            r2.setTextSize(r0, r3)
            boolean r3 = r5.mTextAllCaps
            if (r3 == 0) goto L44
            java.lang.CharSequence r3 = r2.getText()
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = r3.toUpperCase()
            r2.setText(r3)
        L44:
            int r3 = r5.mTextBold
            r4 = 2
            if (r3 != r4) goto L52
            android.text.TextPaint r2 = r2.getPaint()
            r3 = 1
            r2.setFakeBoldText(r3)
            goto L5b
        L52:
            if (r3 != 0) goto L5b
            android.text.TextPaint r2 = r2.getPaint()
            r2.setFakeBoldText(r0)
        L5b:
            int r1 = r1 + 1
            goto L7
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.bFn2n0():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void gvsk83() {
        /*
            r11 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r11.mTabsContainer
            int r1 = r11.mCurrentTab
            android.view.View r0 = r0.getChildAt(r1)
            int r1 = r0.getLeft()
            float r1 = (float) r1
            int r0 = r0.getRight()
            float r0 = (float) r0
            android.graphics.Rect r2 = r11.mIndicatorRect
            int r1 = (int) r1
            r2.left = r1
            android.graphics.Rect r1 = r11.mIndicatorRect
            int r0 = (int) r0
            r1.right = r0
            boolean r0 = r11.mIndicatorAnimEnable
            r1 = 7
            r2 = 6
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 0
            r8 = 1
            if (r0 != 0) goto L74
            int r0 = r11.mCurrentTab
            r9 = 0
            if (r0 != 0) goto L47
            float[] r0 = r11.mRadiusArr
            float r10 = r11.mIndicatorCornerRadius
            r0[r7] = r10
            r0[r8] = r10
            r0[r6] = r9
            r0[r5] = r9
            r0[r4] = r9
            r0[r3] = r9
            r0[r2] = r10
            r0[r1] = r10
            goto L88
        L47:
            int r10 = r11.mTabCount
            int r10 = r10 - r8
            if (r0 != r10) goto L61
            float[] r0 = r11.mRadiusArr
            r0[r7] = r9
            r0[r8] = r9
            float r7 = r11.mIndicatorCornerRadius
            r0[r6] = r7
            r0[r5] = r7
            r0[r4] = r7
            r0[r3] = r7
            r0[r2] = r9
            r0[r1] = r9
            goto L88
        L61:
            float[] r0 = r11.mRadiusArr
            r0[r7] = r9
            r0[r8] = r9
            r0[r6] = r9
            r0[r5] = r9
            r0[r4] = r9
            r0[r3] = r9
            r0[r2] = r9
            r0[r1] = r9
            goto L88
        L74:
            float[] r0 = r11.mRadiusArr
            float r9 = r11.mIndicatorCornerRadius
            r0[r7] = r9
            r0[r8] = r9
            r0[r6] = r9
            r0[r5] = r9
            r0[r4] = r9
            r0[r3] = r9
            r0[r2] = r9
            r0[r1] = r9
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.gvsk83():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void obtainAttributes(android.content.Context r7, android.util.AttributeSet r8) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.obtainAttributes(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void wH9Aa8(int r7) {
        /*
            r6 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            r1 = r0
        L7:
            int r2 = r6.mTabCount
            if (r1 >= r2) goto L37
            android.widget.LinearLayout r2 = r6.mTabsContainer
            android.view.View r2 = r2.getChildAt(r1)
            r3 = 1
            if (r1 != r7) goto L16
            r4 = r3
            goto L17
        L16:
            r4 = r0
        L17:
            int r5 = vUK9P3.tRH2F4.cqs4C8.R.id.tv_tab_title
            android.view.View r2 = r2.findViewById(r5)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r4 == 0) goto L24
            int r5 = r6.mTextSelectColor
            goto L26
        L24:
            int r5 = r6.mTextUnselectColor
        L26:
            r2.setTextColor(r5)
            int r5 = r6.mTextBold
            if (r5 != r3) goto L34
            android.text.TextPaint r2 = r2.getPaint()
            r2.setFakeBoldText(r4)
        L34:
            int r1 = r1 + 1
            goto L7
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.wH9Aa8(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private void x7wVf7() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r4.mTabsContainer
            int r1 = r4.mCurrentTab
            android.view.View r0 = r0.getChildAt(r1)
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r1 = r4.mCurrentP
            int r2 = r0.getLeft()
            float r2 = (float) r2
            r1.left = r2
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r1 = r4.mCurrentP
            int r0 = r0.getRight()
            float r0 = (float) r0
            r1.right = r0
            android.widget.LinearLayout r0 = r4.mTabsContainer
            int r1 = r4.mLastTab
            android.view.View r0 = r0.getChildAt(r1)
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r1 = r4.mLastP
            int r2 = r0.getLeft()
            float r2 = (float) r2
            r1.left = r2
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r1 = r4.mLastP
            int r0 = r0.getRight()
            float r0 = (float) r0
            r1.right = r0
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r0 = r4.mLastP
            float r0 = r0.left
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r1 = r4.mCurrentP
            float r1 = r1.left
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L55
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r0 = r4.mLastP
            float r0 = r0.right
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r1 = r4.mCurrentP
            float r1 = r1.right
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L55
            r4.invalidate()
            goto L8c
        L55:
            android.animation.ValueAnimator r0 = r4.mValueAnimator
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r1 = r4.mLastP
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r2 = r4.mCurrentP
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            r0.setObjectValues(r1)
            boolean r0 = r4.mIndicatorBounceEnable
            if (r0 == 0) goto L6d
            android.animation.ValueAnimator r0 = r4.mValueAnimator
            android.view.animation.OvershootInterpolator r1 = r4.mInterpolator
            r0.setInterpolator(r1)
        L6d:
            long r0 = r4.mIndicatorAnimDuration
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L80
            boolean r0 = r4.mIndicatorBounceEnable
            if (r0 == 0) goto L7c
            r0 = 500(0x1f4, double:2.47E-321)
            goto L7e
        L7c:
            r0 = 250(0xfa, double:1.235E-321)
        L7e:
            r4.mIndicatorAnimDuration = r0
        L80:
            android.animation.ValueAnimator r0 = r4.mValueAnimator
            long r1 = r4.mIndicatorAnimDuration
            r0.setDuration(r1)
            android.animation.ValueAnimator r0 = r4.mValueAnimator
            r0.start()
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.x7wVf7():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getCurrentTab() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mCurrentTab
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getCurrentTab():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getDividerColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mDividerColor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getDividerColor():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getDividerPadding() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mDividerPadding
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getDividerPadding():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getDividerWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mDividerWidth
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getDividerWidth():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public long getIndicatorAnimDuration() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            long r0 = r2.mIndicatorAnimDuration
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getIndicatorAnimDuration():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getIndicatorColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mIndicatorColor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getIndicatorColor():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getIndicatorCornerRadius() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mIndicatorCornerRadius
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getIndicatorCornerRadius():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getIndicatorHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mIndicatorHeight
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getIndicatorHeight():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getIndicatorMarginBottom() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mIndicatorMarginBottom
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getIndicatorMarginBottom():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getIndicatorMarginLeft() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mIndicatorMarginLeft
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getIndicatorMarginLeft():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getIndicatorMarginRight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mIndicatorMarginRight
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getIndicatorMarginRight():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getIndicatorMarginTop() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mIndicatorMarginTop
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getIndicatorMarginTop():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6 getMsgView(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTabCount
            if (r2 < r0) goto Lb
            int r2 = r0 + (-1)
        Lb:
            android.widget.LinearLayout r0 = r1.mTabsContainer
            android.view.View r2 = r0.getChildAt(r2)
            int r0 = vUK9P3.tRH2F4.cqs4C8.R.id.rtv_msg_tip
            android.view.View r2 = r2.findViewById(r0)
            vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6 r2 = (vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getMsgView(int):vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTabCount() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTabCount
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getTabCount():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTabPadding() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mTabPadding
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getTabPadding():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTabWidth() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mTabWidth
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getTabWidth():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTextBold() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTextBold
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getTextBold():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTextSelectColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTextSelectColor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getTextSelectColor():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTextUnselectColor() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTextUnselectColor
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getTextUnselectColor():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public float getTextsize() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            float r0 = r1.mTextsize
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getTextsize():float");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public android.widget.TextView getTitleView(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r1.mTabsContainer
            android.view.View r2 = r0.getChildAt(r2)
            int r0 = vUK9P3.tRH2F4.cqs4C8.R.id.tv_tab_title
            android.view.View r2 = r2.findViewById(r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.getTitleView(int):android.widget.TextView");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void hideMsg(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTabCount
            if (r2 < r0) goto Lb
            int r2 = r0 + (-1)
        Lb:
            android.widget.LinearLayout r0 = r1.mTabsContainer
            android.view.View r2 = r0.getChildAt(r2)
            int r0 = vUK9P3.tRH2F4.cqs4C8.R.id.rtv_msg_tip
            android.view.View r2 = r2.findViewById(r0)
            vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6 r2 = (vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6) r2
            if (r2 == 0) goto L20
            r0 = 8
            r2.setVisibility(r0)
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.hideMsg(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isIndicatorAnimEnable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIndicatorAnimEnable
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.isIndicatorAnimEnable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isIndicatorBounceEnable() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mIndicatorBounceEnable
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.isIndicatorBounceEnable():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isTabSpaceEqual() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mTabSpaceEqual
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.isTabSpaceEqual():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isTextAllCaps() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mTextAllCaps
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.isTextAllCaps():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void notifyDataSetChanged() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.LinearLayout r0 = r4.mTabsContainer
            r0.removeAllViews()
            java.lang.String[] r0 = r4.mTitles
            int r0 = r0.length
            r4.mTabCount = r0
            r0 = 0
        L10:
            int r1 = r4.mTabCount
            if (r0 >= r1) goto L2a
            android.content.Context r1 = r4.mContext
            int r2 = vUK9P3.tRH2F4.cqs4C8.R.layout.layout_tab_segment
            r3 = 0
            android.view.View r1 = android.view.View.inflate(r1, r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r1.setTag(r2)
            r4.addTab(r0, r1)
            int r0 = r0 + 1
            goto L10
        L2a:
            r4.bFn2n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.notifyDataSetChanged():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(android.animation.ValueAnimator r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            java.lang.Object r3 = r3.getAnimatedValue()
            vUK9P3.tRH2F4.cqs4C8.lzTRU6$kQiPk4 r3 = (vUK9P3.tRH2F4.cqs4C8.lzTRU6.kQiPk4) r3
            android.graphics.Rect r0 = r2.mIndicatorRect
            float r1 = r3.left
            int r1 = (int) r1
            r0.left = r1
            android.graphics.Rect r0 = r2.mIndicatorRect
            float r3 = r3.right
            int r3 = (int) r3
            r0.right = r3
            r2.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.onAnimationUpdate(android.animation.ValueAnimator):void");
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
    protected void onDraw(android.graphics.Canvas r13) {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.onDraw(android.graphics.Canvas):void");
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
            if (r0 == 0) goto L32
            android.os.Bundle r2 = (android.os.Bundle) r2
            java.lang.String r0 = "nVR"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            int r0 = r2.getInt(r0)
            r1.mCurrentTab = r0
            java.lang.String r0 = "nVW"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            android.os.Parcelable r2 = r2.getParcelable(r0)
            int r0 = r1.mCurrentTab
            if (r0 == 0) goto L32
            android.widget.LinearLayout r0 = r1.mTabsContainer
            int r0 = r0.getChildCount()
            if (r0 <= 0) goto L32
            int r0 = r1.mCurrentTab
            r1.wH9Aa8(r0)
        L32:
            super.onRestoreInstanceState(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.onRestoreInstanceState(android.os.Parcelable):void");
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
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "nVU"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            android.os.Parcelable r2 = super.onSaveInstanceState()
            r0.putParcelable(r1, r2)
            java.lang.String r1 = "nVf"
            java.lang.String r1 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r1)
            int r2 = r3.mCurrentTab
            r0.putInt(r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.onSaveInstanceState():android.os.Parcelable");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setCurrentTab(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mCurrentTab
            r1.mLastTab = r0
            r1.mCurrentTab = r2
            r1.wH9Aa8(r2)
            vUK9P3.tRH2F4.cqs4C8.zQOAa7.mDSxG2 r0 = r1.mFragmentChangeManager
            if (r0 == 0) goto L15
            r0.setFragments(r2)
        L15:
            boolean r2 = r1.mIndicatorAnimEnable
            if (r2 == 0) goto L1d
            r1.x7wVf7()
            goto L20
        L1d:
            r1.invalidate()
        L20:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setCurrentTab(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDividerColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDividerColor = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setDividerColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDividerPadding(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.z8qBx0(r2)
            float r2 = (float) r2
            r1.mDividerPadding = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setDividerPadding(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDividerWidth(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.z8qBx0(r2)
            float r2 = (float) r2
            r1.mDividerWidth = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setDividerWidth(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIndicatorAnimDuration(long r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIndicatorAnimDuration = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setIndicatorAnimDuration(long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIndicatorAnimEnable(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIndicatorAnimEnable = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setIndicatorAnimEnable(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIndicatorBounceEnable(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIndicatorBounceEnable = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setIndicatorBounceEnable(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIndicatorColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mIndicatorColor = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setIndicatorColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIndicatorCornerRadius(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.z8qBx0(r2)
            float r2 = (float) r2
            r1.mIndicatorCornerRadius = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setIndicatorCornerRadius(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIndicatorHeight(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.z8qBx0(r2)
            float r2 = (float) r2
            r1.mIndicatorHeight = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setIndicatorHeight(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setIndicatorMargin(float r2, float r3, float r4, float r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.z8qBx0(r2)
            float r2 = (float) r2
            r1.mIndicatorMarginLeft = r2
            int r2 = r1.z8qBx0(r3)
            float r2 = (float) r2
            r1.mIndicatorMarginTop = r2
            int r2 = r1.z8qBx0(r4)
            float r2 = (float) r2
            r1.mIndicatorMarginRight = r2
            int r2 = r1.z8qBx0(r5)
            float r2 = (float) r2
            r1.mIndicatorMarginBottom = r2
            r1.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setIndicatorMargin(float, float, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setMsgMargin(int r4, float r5, float r6) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mTabCount
            if (r4 < r0) goto Lb
            int r4 = r0 + (-1)
        Lb:
            android.widget.LinearLayout r0 = r3.mTabsContainer
            android.view.View r4 = r0.getChildAt(r4)
            int r0 = vUK9P3.tRH2F4.cqs4C8.R.id.rtv_msg_tip
            android.view.View r0 = r4.findViewById(r0)
            vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6 r0 = (vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6) r0
            if (r0 == 0) goto L68
            int r1 = vUK9P3.tRH2F4.cqs4C8.R.id.tv_tab_title
            android.view.View r4 = r4.findViewById(r1)
            android.widget.TextView r4 = (android.widget.TextView) r4
            android.graphics.Paint r1 = r3.mTextPaint
            float r2 = r3.mTextsize
            r1.setTextSize(r2)
            android.graphics.Paint r1 = r3.mTextPaint
            java.lang.CharSequence r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            r1.measureText(r4)
            android.graphics.Paint r4 = r3.mTextPaint
            float r4 = r4.descent()
            android.graphics.Paint r1 = r3.mTextPaint
            float r1 = r1.ascent()
            float r4 = r4 - r1
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r5 = r3.z8qBx0(r5)
            r1.leftMargin = r5
            int r5 = r3.mHeight
            if (r5 <= 0) goto L5f
            float r5 = (float) r5
            float r5 = r5 - r4
            int r4 = (int) r5
            int r4 = r4 / 2
            int r5 = r3.z8qBx0(r6)
            int r4 = r4 - r5
            goto L63
        L5f:
            int r4 = r3.z8qBx0(r6)
        L63:
            r1.topMargin = r4
            r0.setLayoutParams(r1)
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setMsgMargin(int, float, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnTabSelectListener(vUK9P3.tRH2F4.cqs4C8.tesxu8.mTMJu0 r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setOnTabSelectListener(vUK9P3.tRH2F4.cqs4C8.tesxu8.mTMJu0):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTabData(java.lang.String[] r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto L10
            int r0 = r2.length
            if (r0 == 0) goto L10
            r1.mTitles = r2
            r1.notifyDataSetChanged()
            return
        L10:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "nVG"
            java.lang.String r0 = ucu082.tv5zP4.jH2Jx5.s7Rg00(r0)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTabData(java.lang.String[]):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTabData(java.lang.String[] r2, androidx.fragment.app.FragmentActivity r3, int r4, java.util.ArrayList<androidx.fragment.app.Fragment> r5) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            vUK9P3.tRH2F4.cqs4C8.zQOAa7.mDSxG2 r0 = new vUK9P3.tRH2F4.cqs4C8.zQOAa7.mDSxG2
            androidx.fragment.app.FragmentManager r3 = r3.getSupportFragmentManager()
            r0.<init>(r3, r4, r5)
            r1.mFragmentChangeManager = r0
            r1.setTabData(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTabData(java.lang.String[], androidx.fragment.app.FragmentActivity, int, java.util.ArrayList):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTabPadding(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.z8qBx0(r2)
            float r2 = (float) r2
            r1.mTabPadding = r2
            r1.bFn2n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTabPadding(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTabSpaceEqual(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTabSpaceEqual = r2
            r1.bFn2n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTabSpaceEqual(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTabWidth(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.z8qBx0(r2)
            float r2 = (float) r2
            r1.mTabWidth = r2
            r1.bFn2n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTabWidth(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextAllCaps(boolean r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextAllCaps = r2
            r1.bFn2n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTextAllCaps(boolean):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextBold(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextBold = r2
            r1.bFn2n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTextBold(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextSelectColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextSelectColor = r2
            r1.bFn2n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTextSelectColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextUnselectColor(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mTextUnselectColor = r2
            r1.bFn2n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTextUnselectColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextsize(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r2 = r1.z95Nf4(r2)
            float r2 = (float) r2
            r1.mTextsize = r2
            r1.bFn2n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.setTextsize(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void showDot(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mTabCount
            if (r2 < r0) goto Lb
            int r2 = r0 + (-1)
        Lb:
            r0 = 0
            r1.showMsg(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.showDot(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void showMsg(int r4, int r5) {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r3.mTabCount
            r1 = 1
            if (r4 < r0) goto Lc
            int r4 = r0 + (-1)
        Lc:
            android.widget.LinearLayout r0 = r3.mTabsContainer
            android.view.View r0 = r0.getChildAt(r4)
            int r2 = vUK9P3.tRH2F4.cqs4C8.R.id.rtv_msg_tip
            android.view.View r0 = r0.findViewById(r2)
            vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6 r0 = (vUK9P3.tRH2F4.cqs4C8.daLbx7.dugmz6) r0
            if (r0 == 0) goto L44
            vUK9P3.tRH2F4.cqs4C8.zQOAa7.kwlni0.show(r0, r5)
            android.util.SparseArray<java.lang.Boolean> r5 = r3.mInitSetMap
            java.lang.Object r5 = r5.get(r4)
            if (r5 == 0) goto L36
            android.util.SparseArray<java.lang.Boolean> r5 = r3.mInitSetMap
            java.lang.Object r5 = r5.get(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L36
            return
        L36:
            r5 = 1073741824(0x40000000, float:2.0)
            r3.setMsgMargin(r4, r5, r5)
            android.util.SparseArray<java.lang.Boolean> r5 = r3.mInitSetMap
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r5.put(r4, r0)
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.showMsg(int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected int z8qBx0(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r1.mContext
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r2 = r2 * r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r0
            int r2 = (int) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.z8qBx0(float):int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected int z95Nf4(float r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r1.mContext
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.scaledDensity
            float r2 = r2 * r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r0
            int r2 = (int) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: vUK9P3.tRH2F4.cqs4C8.lzTRU6.z95Nf4(float):int");
    }
}
