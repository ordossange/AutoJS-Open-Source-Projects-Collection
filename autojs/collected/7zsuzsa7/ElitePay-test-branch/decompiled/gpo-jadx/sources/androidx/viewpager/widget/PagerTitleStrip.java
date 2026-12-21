package androidx.viewpager.widget;

import android.database.DataSetObserver;
import android.text.method.SingleLineTransformationMethod;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.DecorView
public class PagerTitleStrip extends ViewGroup {
    private static final int[] ATTRS;
    private static final float SIDE_ALPHA = 0.6f;
    private static final int[] TEXT_ATTRS;
    private static final int TEXT_SPACING = 16;
    TextView mCurrText;
    private int mGravity;
    private int mLastKnownCurrentPage;
    float mLastKnownPositionOffset;
    TextView mNextText;
    private int mNonPrimaryAlpha;
    private final PageListener mPageListener;
    ViewPager mPager;
    TextView mPrevText;
    private int mScaledTextSpacing;
    int mTextColor;
    private boolean mUpdatingPositions;
    private boolean mUpdatingText;
    private WeakReference<PagerAdapter> mWatchingAdapter;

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
            r0 = 16842904(0x1010098, float:2.3693984E-38)
            r1 = 16842927(0x10100af, float:2.3694048E-38)
            r2 = 16842804(0x1010034, float:2.3693704E-38)
            r3 = 16842901(0x1010095, float:2.3693976E-38)
            int[] r0 = new int[]{r2, r3, r0, r1}
            androidx.viewpager.widget.PagerTitleStrip.ATTRS = r0
            r0 = 16843660(0x101038c, float:2.3696103E-38)
            int[] r0 = new int[]{r0}
            androidx.viewpager.widget.PagerTitleStrip.TEXT_ATTRS = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.<clinit>():void");
    }

    private static class SingleLineAllCapsTransform extends SingleLineTransformationMethod {
        private Locale mLocale;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        SingleLineAllCapsTransform(android.content.Context r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>()
                android.content.res.Resources r2 = r2.getResources()
                android.content.res.Configuration r2 = r2.getConfiguration()
                java.util.Locale r2 = r2.locale
                r1.mLocale = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.SingleLineAllCapsTransform.<init>(android.content.Context):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public java.lang.CharSequence getTransformation(java.lang.CharSequence r2, android.view.View r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                java.lang.CharSequence r2 = super.getTransformation(r2, r3)
                if (r2 == 0) goto L16
                java.lang.String r2 = r2.toString()
                java.util.Locale r3 = r1.mLocale
                java.lang.String r2 = r2.toUpperCase(r3)
                goto L17
            L16:
                r2 = 0
            L17:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.SingleLineAllCapsTransform.getTransformation(java.lang.CharSequence, android.view.View):java.lang.CharSequence");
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
    private static void setSingleLineAllCaps(android.widget.TextView r2) {
        /*
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform r0 = new androidx.viewpager.widget.PagerTitleStrip$SingleLineAllCapsTransform
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.setTransformationMethod(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.setSingleLineAllCaps(android.widget.TextView):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PagerTitleStrip(android.content.Context r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public PagerTitleStrip(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextSpacing(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mScaledTextSpacing = r2
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.setTextSpacing(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public int getTextSpacing() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = r1.mScaledTextSpacing
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.getTextSpacing():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setNonPrimaryAlpha(float r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 * r0
            int r3 = (int) r3
            r3 = r3 & 255(0xff, float:3.57E-43)
            r2.mNonPrimaryAlpha = r3
            int r3 = r3 << 24
            int r0 = r2.mTextColor
            r1 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = r0 & r1
            r3 = r3 | r0
            android.widget.TextView r0 = r2.mPrevText
            r0.setTextColor(r3)
            android.widget.TextView r0 = r2.mNextText
            r0.setTextColor(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.setNonPrimaryAlpha(float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextColor(int r3) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r2.mTextColor = r3
            android.widget.TextView r0 = r2.mCurrText
            r0.setTextColor(r3)
            int r3 = r2.mNonPrimaryAlpha
            int r3 = r3 << 24
            int r0 = r2.mTextColor
            r1 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = r0 & r1
            r3 = r3 | r0
            android.widget.TextView r0 = r2.mPrevText
            r0.setTextColor(r3)
            android.widget.TextView r0 = r2.mNextText
            r0.setTextColor(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.setTextColor(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setTextSize(int r2, float r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.TextView r0 = r1.mPrevText
            r0.setTextSize(r2, r3)
            android.widget.TextView r0 = r1.mCurrText
            r0.setTextSize(r2, r3)
            android.widget.TextView r0 = r1.mNextText
            r0.setTextSize(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.setTextSize(int, float):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setGravity(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mGravity = r2
            r1.requestLayout()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.setGravity(int):void");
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
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onAttachedToWindow()
            android.view.ViewParent r0 = r3.getParent()
            boolean r1 = r0 instanceof androidx.viewpager.widget.ViewPager
            if (r1 == 0) goto L32
            androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
            androidx.viewpager.widget.PagerAdapter r1 = r0.getAdapter()
            androidx.viewpager.widget.PagerTitleStrip$PageListener r2 = r3.mPageListener
            r0.setInternalPageChangeListener(r2)
            androidx.viewpager.widget.PagerTitleStrip$PageListener r2 = r3.mPageListener
            r0.addOnAdapterChangeListener(r2)
            r3.mPager = r0
            java.lang.ref.WeakReference<androidx.viewpager.widget.PagerAdapter> r0 = r3.mWatchingAdapter
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r0.get()
            androidx.viewpager.widget.PagerAdapter r0 = (androidx.viewpager.widget.PagerAdapter) r0
            goto L2e
        L2d:
            r0 = 0
        L2e:
            r3.updateAdapter(r0, r1)
            return
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "PagerTitleStrip must be a direct child of a ViewPager."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.onAttachedToWindow():void");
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
    protected void onDetachedFromWindow() {
        /*
            r3 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDetachedFromWindow()
            androidx.viewpager.widget.ViewPager r0 = r3.mPager
            if (r0 == 0) goto L22
            androidx.viewpager.widget.PagerAdapter r0 = r0.getAdapter()
            r1 = 0
            r3.updateAdapter(r0, r1)
            androidx.viewpager.widget.ViewPager r0 = r3.mPager
            r0.setInternalPageChangeListener(r1)
            androidx.viewpager.widget.ViewPager r0 = r3.mPager
            androidx.viewpager.widget.PagerTitleStrip$PageListener r2 = r3.mPageListener
            r0.removeOnAdapterChangeListener(r2)
            r3.mPager = r1
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.onDetachedFromWindow():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void updateText(int r6, androidx.viewpager.widget.PagerAdapter r7) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r0 = 0
            if (r7 == 0) goto Ld
            int r1 = r7.getCount()
            goto Le
        Ld:
            r1 = r0
        Le:
            r2 = 1
            r5.mUpdatingText = r2
            r3 = 0
            if (r6 < r2) goto L1d
            if (r7 == 0) goto L1d
            int r2 = r6 + (-1)
            java.lang.CharSequence r2 = r7.getPageTitle(r2)
            goto L1e
        L1d:
            r2 = r3
        L1e:
            android.widget.TextView r4 = r5.mPrevText
            r4.setText(r2)
            android.widget.TextView r2 = r5.mCurrText
            if (r7 == 0) goto L2e
            if (r6 >= r1) goto L2e
            java.lang.CharSequence r4 = r7.getPageTitle(r6)
            goto L2f
        L2e:
            r4 = r3
        L2f:
            r2.setText(r4)
            int r2 = r6 + 1
            if (r2 >= r1) goto L3c
            if (r7 == 0) goto L3c
            java.lang.CharSequence r3 = r7.getPageTitle(r2)
        L3c:
            android.widget.TextView r7 = r5.mNextText
            r7.setText(r3)
            int r7 = r5.getWidth()
            int r1 = r5.getPaddingLeft()
            int r7 = r7 - r1
            int r1 = r5.getPaddingRight()
            int r7 = r7 - r1
            float r7 = (float) r7
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            float r7 = r7 * r1
            int r7 = (int) r7
            int r7 = java.lang.Math.max(r0, r7)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r1)
            int r2 = r5.getHeight()
            int r3 = r5.getPaddingTop()
            int r2 = r2 - r3
            int r3 = r5.getPaddingBottom()
            int r2 = r2 - r3
            int r2 = java.lang.Math.max(r0, r2)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r1)
            android.widget.TextView r2 = r5.mPrevText
            r2.measure(r7, r1)
            android.widget.TextView r2 = r5.mCurrText
            r2.measure(r7, r1)
            android.widget.TextView r2 = r5.mNextText
            r2.measure(r7, r1)
            r5.mLastKnownCurrentPage = r6
            boolean r7 = r5.mUpdatingPositions
            if (r7 != 0) goto L8f
            float r7 = r5.mLastKnownPositionOffset
            r5.updateTextPositions(r6, r7, r0)
        L8f:
            r5.mUpdatingText = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.updateText(int, androidx.viewpager.widget.PagerAdapter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r1.mUpdatingText
            if (r0 != 0) goto Lc
            super.requestLayout()
        Lc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.requestLayout():void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void updateAdapter(androidx.viewpager.widget.PagerAdapter r2, androidx.viewpager.widget.PagerAdapter r3) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            if (r2 == 0) goto Lf
            androidx.viewpager.widget.PagerTitleStrip$PageListener r0 = r1.mPageListener
            r2.unregisterDataSetObserver(r0)
            r2 = 0
            r1.mWatchingAdapter = r2
        Lf:
            if (r3 == 0) goto L1d
            androidx.viewpager.widget.PagerTitleStrip$PageListener r2 = r1.mPageListener
            r3.registerDataSetObserver(r2)
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r3)
            r1.mWatchingAdapter = r2
        L1d:
            androidx.viewpager.widget.ViewPager r2 = r1.mPager
            if (r2 == 0) goto L32
            r0 = -1
            r1.mLastKnownCurrentPage = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.mLastKnownPositionOffset = r0
            int r2 = r2.getCurrentItem()
            r1.updateText(r2, r3)
            r1.requestLayout()
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.updateAdapter(androidx.viewpager.widget.PagerAdapter, androidx.viewpager.widget.PagerAdapter):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void updateTextPositions(int r18, float r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.updateTextPositions(int, float, boolean):void");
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
    protected void onMeasure(int r8, int r9) {
        /*
            r7 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            int r0 = android.view.View.MeasureSpec.getMode(r8)
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 != r1) goto L62
            int r0 = r7.getPaddingTop()
            int r2 = r7.getPaddingBottom()
            int r0 = r0 + r2
            r2 = -2
            int r3 = getChildMeasureSpec(r9, r0, r2)
            int r4 = android.view.View.MeasureSpec.getSize(r8)
            float r5 = (float) r4
            r6 = 1045220557(0x3e4ccccd, float:0.2)
            float r5 = r5 * r6
            int r5 = (int) r5
            int r8 = getChildMeasureSpec(r8, r5, r2)
            android.widget.TextView r2 = r7.mPrevText
            r2.measure(r8, r3)
            android.widget.TextView r2 = r7.mCurrText
            r2.measure(r8, r3)
            android.widget.TextView r2 = r7.mNextText
            r2.measure(r8, r3)
            int r8 = android.view.View.MeasureSpec.getMode(r9)
            if (r8 != r1) goto L43
            int r8 = android.view.View.MeasureSpec.getSize(r9)
            goto L52
        L43:
            android.widget.TextView r8 = r7.mCurrText
            int r8 = r8.getMeasuredHeight()
            int r1 = r7.getMinHeight()
            int r8 = r8 + r0
            int r8 = java.lang.Math.max(r1, r8)
        L52:
            android.widget.TextView r0 = r7.mCurrText
            int r0 = r0.getMeasuredState()
            int r0 = r0 << 16
            int r8 = android.view.View.resolveSizeAndState(r8, r9, r0)
            r7.setMeasuredDimension(r4, r8)
            return
        L62:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Must measure with an exact width"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.onMeasure(int, int):void");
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
            androidx.viewpager.widget.ViewPager r2 = r1.mPager
            if (r2 == 0) goto L18
            float r2 = r1.mLastKnownPositionOffset
            r3 = 0
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 < 0) goto L11
            goto L12
        L11:
            r2 = r3
        L12:
            int r3 = r1.mLastKnownCurrentPage
            r4 = 1
            r1.updateTextPositions(r3, r2, r4)
        L18:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.onLayout(boolean, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    int getMinHeight() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.graphics.drawable.Drawable r0 = r1.getBackground()
            if (r0 == 0) goto L10
            int r0 = r0.getIntrinsicHeight()
            goto L11
        L10:
            r0 = 0
        L11:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.getMinHeight():int");
    }

    private class PageListener extends DataSetObserver implements ViewPager.OnPageChangeListener, ViewPager.OnAdapterChangeListener {
        private int mScrollState;
        final /* synthetic */ PagerTitleStrip this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        PageListener(androidx.viewpager.widget.PagerTitleStrip r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.PageListener.<init>(androidx.viewpager.widget.PagerTitleStrip):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r2, float r3, int r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r4 = 1056964608(0x3f000000, float:0.5)
                int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r4 <= 0) goto Ld
                int r2 = r2 + 1
            Ld:
                androidx.viewpager.widget.PagerTitleStrip r4 = r1.this$0
                r0 = 0
                r4.updateTextPositions(r2, r3, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.PageListener.onPageScrolled(int, float, int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            /*
                r3 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r4 = r3.mScrollState
                if (r4 != 0) goto L35
                androidx.viewpager.widget.PagerTitleStrip r4 = r3.this$0
                androidx.viewpager.widget.ViewPager r0 = r4.mPager
                int r0 = r0.getCurrentItem()
                androidx.viewpager.widget.PagerTitleStrip r1 = r3.this$0
                androidx.viewpager.widget.ViewPager r1 = r1.mPager
                androidx.viewpager.widget.PagerAdapter r1 = r1.getAdapter()
                r4.updateText(r0, r1)
                androidx.viewpager.widget.PagerTitleStrip r4 = r3.this$0
                float r4 = r4.mLastKnownPositionOffset
                r0 = 0
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 < 0) goto L29
                androidx.viewpager.widget.PagerTitleStrip r4 = r3.this$0
                float r0 = r4.mLastKnownPositionOffset
            L29:
                androidx.viewpager.widget.PagerTitleStrip r4 = r3.this$0
                androidx.viewpager.widget.ViewPager r1 = r4.mPager
                int r1 = r1.getCurrentItem()
                r2 = 1
                r4.updateTextPositions(r1, r0, r2)
            L35:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.PageListener.onPageSelected(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.mScrollState = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.PageListener.onPageScrollStateChanged(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        public void onAdapterChanged(androidx.viewpager.widget.ViewPager r2, androidx.viewpager.widget.PagerAdapter r3, androidx.viewpager.widget.PagerAdapter r4) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.viewpager.widget.PagerTitleStrip r2 = r1.this$0
                r2.updateAdapter(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.PageListener.onAdapterChanged(androidx.viewpager.widget.ViewPager, androidx.viewpager.widget.PagerAdapter, androidx.viewpager.widget.PagerAdapter):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.database.DataSetObserver
        public void onChanged() {
            /*
                r4 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.viewpager.widget.PagerTitleStrip r0 = r4.this$0
                androidx.viewpager.widget.ViewPager r1 = r0.mPager
                int r1 = r1.getCurrentItem()
                androidx.viewpager.widget.PagerTitleStrip r2 = r4.this$0
                androidx.viewpager.widget.ViewPager r2 = r2.mPager
                androidx.viewpager.widget.PagerAdapter r2 = r2.getAdapter()
                r0.updateText(r1, r2)
                androidx.viewpager.widget.PagerTitleStrip r0 = r4.this$0
                float r0 = r0.mLastKnownPositionOffset
                r1 = 0
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 < 0) goto L25
                androidx.viewpager.widget.PagerTitleStrip r0 = r4.this$0
                float r1 = r0.mLastKnownPositionOffset
            L25:
                androidx.viewpager.widget.PagerTitleStrip r0 = r4.this$0
                androidx.viewpager.widget.ViewPager r2 = r0.mPager
                int r2 = r2.getCurrentItem()
                r3 = 1
                r0.updateTextPositions(r2, r1, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.PagerTitleStrip.PageListener.onChanged():void");
        }
    }
}
