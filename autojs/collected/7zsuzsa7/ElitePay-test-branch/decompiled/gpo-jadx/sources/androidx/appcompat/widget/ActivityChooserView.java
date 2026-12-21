package androidx.appcompat.widget;

import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.core.view.ActionProvider;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup implements ActivityChooserModel.ActivityChooserModelClient {
    private final View mActivityChooserContent;
    private final Drawable mActivityChooserContentBackground;
    final ActivityChooserViewAdapter mAdapter;
    private final Callbacks mCallbacks;
    private int mDefaultActionButtonContentDescription;
    final FrameLayout mDefaultActivityButton;
    private final ImageView mDefaultActivityButtonImage;
    final FrameLayout mExpandActivityOverflowButton;
    private final ImageView mExpandActivityOverflowButtonImage;
    int mInitialActivityCount;
    private boolean mIsAttachedToWindow;
    boolean mIsSelectingDefaultActivity;
    private final int mListPopupMaxWidth;
    private ListPopupWindow mListPopupWindow;
    final DataSetObserver mModelDataSetObserver;
    PopupWindow.OnDismissListener mOnDismissListener;
    private final ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener;
    ActionProvider mProvider;

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ActivityChooserView(android.content.Context r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.<init>(android.content.Context):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ActivityChooserView(android.content.Context r2, android.util.AttributeSet r3) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public ActivityChooserView(android.content.Context r11, android.util.AttributeSet r12, int r13) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // androidx.appcompat.widget.ActivityChooserModel.ActivityChooserModelClient
    public void setActivityChooserModel(androidx.appcompat.widget.ActivityChooserModel r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r1.mAdapter
            r0.setDataModel(r2)
            boolean r2 = r1.isShowingPopup()
            if (r2 == 0) goto L16
            r1.dismissPopup()
            r1.showPopup()
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.setActivityChooserModel(androidx.appcompat.widget.ActivityChooserModel):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setExpandActivityOverflowButtonDrawable(android.graphics.drawable.Drawable r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.widget.ImageView r0 = r1.mExpandActivityOverflowButtonImage
            r0.setImageDrawable(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.setExpandActivityOverflowButtonDrawable(android.graphics.drawable.Drawable):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setExpandActivityOverflowButtonContentDescription(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.content.Context r0 = r1.getContext()
            java.lang.String r2 = r0.getString(r2)
            android.widget.ImageView r0 = r1.mExpandActivityOverflowButtonImage
            r0.setContentDescription(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.setExpandActivityOverflowButtonContentDescription(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setProvider(androidx.core.view.ActionProvider r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mProvider = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.setProvider(androidx.core.view.ActionProvider):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean showPopup() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isShowingPopup()
            r1 = 0
            if (r0 != 0) goto L1a
            boolean r0 = r2.mIsAttachedToWindow
            if (r0 != 0) goto L11
            goto L1a
        L11:
            r2.mIsSelectingDefaultActivity = r1
            int r0 = r2.mInitialActivityCount
            r2.showPopupUnchecked(r0)
            r0 = 1
            return r0
        L1a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.showPopup():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void showPopupUnchecked(int r6) {
        /*
            r5 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r5.mAdapter
            androidx.appcompat.widget.ActivityChooserModel r0 = r0.getDataModel()
            if (r0 == 0) goto L9b
            android.view.ViewTreeObserver r0 = r5.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r5.mOnGlobalLayoutListener
            r0.addOnGlobalLayoutListener(r1)
            android.widget.FrameLayout r0 = r5.mDefaultActivityButton
            int r0 = r0.getVisibility()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L22
            r0 = r1
            goto L23
        L22:
            r0 = r2
        L23:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.mAdapter
            int r3 = r3.getActivityCount()
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == r4) goto L3e
            int r4 = r6 + r0
            if (r3 <= r4) goto L3e
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.mAdapter
            r3.setShowFooterView(r1)
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.mAdapter
            int r6 = r6 - r1
            r3.setMaxActivityCount(r6)
            goto L48
        L3e:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.mAdapter
            r3.setShowFooterView(r2)
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.mAdapter
            r3.setMaxActivityCount(r6)
        L48:
            androidx.appcompat.widget.ListPopupWindow r6 = r5.getListPopupWindow()
            boolean r3 = r6.isShowing()
            if (r3 != 0) goto L9a
            boolean r3 = r5.mIsSelectingDefaultActivity
            if (r3 != 0) goto L5f
            if (r0 != 0) goto L59
            goto L5f
        L59:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r5.mAdapter
            r0.setShowDefaultActivity(r2, r2)
            goto L64
        L5f:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r5.mAdapter
            r3.setShowDefaultActivity(r1, r0)
        L64:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r5.mAdapter
            int r0 = r0.measureContentWidth()
            int r3 = r5.mListPopupMaxWidth
            int r0 = java.lang.Math.min(r0, r3)
            r6.setContentWidth(r0)
            r6.show()
            androidx.core.view.ActionProvider r0 = r5.mProvider
            if (r0 == 0) goto L7d
            r0.subUiVisibilityChanged(r1)
        L7d:
            android.widget.ListView r0 = r6.getListView()
            android.content.Context r1 = r5.getContext()
            int r3 = androidx.appcompat.R.string.abc_activitychooserview_choose_application
            java.lang.String r1 = r1.getString(r3)
            r0.setContentDescription(r1)
            android.widget.ListView r6 = r6.getListView()
            android.graphics.drawable.ColorDrawable r0 = new android.graphics.drawable.ColorDrawable
            r0.<init>(r2)
            r6.setSelector(r0)
        L9a:
            return
        L9b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "No data model. Did you call #setDataModel?"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.showPopupUnchecked(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean dismissPopup() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            boolean r0 = r2.isShowingPopup()
            if (r0 == 0) goto L21
            androidx.appcompat.widget.ListPopupWindow r0 = r2.getListPopupWindow()
            r0.dismiss()
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            boolean r1 = r0.isAlive()
            if (r1 == 0) goto L21
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r2.mOnGlobalLayoutListener
            r0.removeGlobalOnLayoutListener(r1)
        L21:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.dismissPopup():boolean");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public boolean isShowingPopup() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.ListPopupWindow r0 = r1.getListPopupWindow()
            boolean r0 = r0.isShowing()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.isShowingPopup():boolean");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onAttachedToWindow()
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r2.mAdapter
            androidx.appcompat.widget.ActivityChooserModel r0 = r0.getDataModel()
            if (r0 == 0) goto L15
            android.database.DataSetObserver r1 = r2.mModelDataSetObserver
            r0.registerObserver(r1)
        L15:
            r0 = 1
            r2.mIsAttachedToWindow = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.onAttachedToWindow():void");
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
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            super.onDetachedFromWindow()
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r2.mAdapter
            androidx.appcompat.widget.ActivityChooserModel r0 = r0.getDataModel()
            if (r0 == 0) goto L15
            android.database.DataSetObserver r1 = r2.mModelDataSetObserver
            r0.unregisterObserver(r1)
        L15:
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            boolean r1 = r0.isAlive()
            if (r1 == 0) goto L24
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r2.mOnGlobalLayoutListener
            r0.removeGlobalOnLayoutListener(r1)
        L24:
            boolean r0 = r2.isShowingPopup()
            if (r0 == 0) goto L2d
            r2.dismissPopup()
        L2d:
            r0 = 0
            r2.mIsAttachedToWindow = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.onDetachedFromWindow():void");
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
    protected void onMeasure(int r3, int r4) {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            android.view.View r0 = r2.mActivityChooserContent
            android.widget.FrameLayout r1 = r2.mDefaultActivityButton
            int r1 = r1.getVisibility()
            if (r1 == 0) goto L19
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            r1 = 1073741824(0x40000000, float:2.0)
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r1)
        L19:
            r2.measureChild(r0, r3, r4)
            int r3 = r0.getMeasuredWidth()
            int r4 = r0.getMeasuredHeight()
            r2.setMeasuredDimension(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.onMeasure(int, int):void");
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
            android.view.View r2 = r1.mActivityChooserContent
            int r5 = r5 - r3
            int r6 = r6 - r4
            r3 = 0
            r2.layout(r3, r3, r5, r6)
            boolean r2 = r1.isShowingPopup()
            if (r2 != 0) goto L16
            r1.dismissPopup()
        L16:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.onLayout(boolean, int, int, int, int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public androidx.appcompat.widget.ActivityChooserModel getDataModel() {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r1.mAdapter
            androidx.appcompat.widget.ActivityChooserModel r0 = r0.getDataModel()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.getDataModel():androidx.appcompat.widget.ActivityChooserModel");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setOnDismissListener(android.widget.PopupWindow.OnDismissListener r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mOnDismissListener = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.setOnDismissListener(android.widget.PopupWindow$OnDismissListener):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setInitialActivityCount(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mInitialActivityCount = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.setInitialActivityCount(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void setDefaultActionButtonContentDescription(int r2) {
        /*
            r1 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            r1.mDefaultActionButtonContentDescription = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.setDefaultActionButtonContentDescription(int):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    androidx.appcompat.widget.ListPopupWindow getListPopupWindow() {
        /*
            r2 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.ListPopupWindow r0 = r2.mListPopupWindow
            if (r0 != 0) goto L32
            androidx.appcompat.widget.ListPopupWindow r0 = new androidx.appcompat.widget.ListPopupWindow
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.mListPopupWindow = r0
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r1 = r2.mAdapter
            r0.setAdapter(r1)
            androidx.appcompat.widget.ListPopupWindow r0 = r2.mListPopupWindow
            r0.setAnchorView(r2)
            androidx.appcompat.widget.ListPopupWindow r0 = r2.mListPopupWindow
            r1 = 1
            r0.setModal(r1)
            androidx.appcompat.widget.ListPopupWindow r0 = r2.mListPopupWindow
            androidx.appcompat.widget.ActivityChooserView$Callbacks r1 = r2.mCallbacks
            r0.setOnItemClickListener(r1)
            androidx.appcompat.widget.ListPopupWindow r0 = r2.mListPopupWindow
            androidx.appcompat.widget.ActivityChooserView$Callbacks r1 = r2.mCallbacks
            r0.setOnDismissListener(r1)
        L32:
            androidx.appcompat.widget.ListPopupWindow r0 = r2.mListPopupWindow
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.getListPopupWindow():androidx.appcompat.widget.ListPopupWindow");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    void updateAppearance() {
        /*
            r4 = this;
            goto L5
        L1:
            r0 = 1
            if (r0 == 0) goto L1
            goto L5
        L5:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r4.mAdapter
            int r0 = r0.getCount()
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L15
            android.widget.FrameLayout r0 = r4.mExpandActivityOverflowButton
            r0.setEnabled(r2)
            goto L1a
        L15:
            android.widget.FrameLayout r0 = r4.mExpandActivityOverflowButton
            r0.setEnabled(r1)
        L1a:
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r4.mAdapter
            int r0 = r0.getActivityCount()
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r4.mAdapter
            int r3 = r3.getHistorySize()
            if (r0 == r2) goto L35
            if (r0 <= r2) goto L2d
            if (r3 <= 0) goto L2d
            goto L35
        L2d:
            android.widget.FrameLayout r0 = r4.mDefaultActivityButton
            r1 = 8
            r0.setVisibility(r1)
            goto L6c
        L35:
            android.widget.FrameLayout r0 = r4.mDefaultActivityButton
            r0.setVisibility(r1)
            androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r4.mAdapter
            android.content.pm.ResolveInfo r0 = r0.getDefaultActivity()
            android.content.Context r1 = r4.getContext()
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            android.widget.ImageView r2 = r4.mDefaultActivityButtonImage
            android.graphics.drawable.Drawable r3 = r0.loadIcon(r1)
            r2.setImageDrawable(r3)
            int r2 = r4.mDefaultActionButtonContentDescription
            if (r2 == 0) goto L6c
            java.lang.CharSequence r0 = r0.loadLabel(r1)
            android.content.Context r1 = r4.getContext()
            int r2 = r4.mDefaultActionButtonContentDescription
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r0 = r1.getString(r2, r0)
            android.widget.FrameLayout r1 = r4.mDefaultActivityButton
            r1.setContentDescription(r0)
        L6c:
            android.widget.FrameLayout r0 = r4.mDefaultActivityButton
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L7c
            android.view.View r0 = r4.mActivityChooserContent
            android.graphics.drawable.Drawable r1 = r4.mActivityChooserContentBackground
            r0.setBackgroundDrawable(r1)
            goto L82
        L7c:
            android.view.View r0 = r4.mActivityChooserContent
            r1 = 0
            r0.setBackgroundDrawable(r1)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.updateAppearance():void");
    }

    private class Callbacks implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        final /* synthetic */ ActivityChooserView this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        Callbacks(androidx.appcompat.widget.ActivityChooserView r2) {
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.Callbacks.<init>(androidx.appcompat.widget.ActivityChooserView):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(android.widget.AdapterView<?> r2, android.view.View r3, int r4, long r5) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                android.widget.Adapter r2 = r2.getAdapter()
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r2 = (androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter) r2
                int r2 = r2.getItemViewType(r4)
                if (r2 == 0) goto L23
                r3 = 1
                if (r2 != r3) goto L1d
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                r3 = 2147483647(0x7fffffff, float:NaN)
                r2.showPopupUnchecked(r3)
                goto L65
            L1d:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                r2.<init>()
                throw r2
            L23:
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                r2.dismissPopup()
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                boolean r2 = r2.mIsSelectingDefaultActivity
                if (r2 == 0) goto L3c
                if (r4 <= 0) goto L65
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r2 = r2.mAdapter
                androidx.appcompat.widget.ActivityChooserModel r2 = r2.getDataModel()
                r2.setDefaultActivity(r4)
                goto L65
            L3c:
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r2 = r2.mAdapter
                boolean r2 = r2.getShowDefaultActivity()
                if (r2 == 0) goto L47
                goto L49
            L47:
                int r4 = r4 + 1
            L49:
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r2 = r2.mAdapter
                androidx.appcompat.widget.ActivityChooserModel r2 = r2.getDataModel()
                android.content.Intent r2 = r2.chooseActivity(r4)
                if (r2 == 0) goto L65
                r3 = 524288(0x80000, float:7.34684E-40)
                r2.addFlags(r3)
                androidx.appcompat.widget.ActivityChooserView r3 = r1.this$0
                android.content.Context r3 = r3.getContext()
                r3.startActivity(r2)
            L65:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.Callbacks.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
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
                androidx.appcompat.widget.ActivityChooserView r0 = r1.this$0
                android.widget.FrameLayout r0 = r0.mDefaultActivityButton
                if (r2 != r0) goto L41
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                r2.dismissPopup()
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r2 = r2.mAdapter
                android.content.pm.ResolveInfo r2 = r2.getDefaultActivity()
                androidx.appcompat.widget.ActivityChooserView r0 = r1.this$0
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r0.mAdapter
                androidx.appcompat.widget.ActivityChooserModel r0 = r0.getDataModel()
                int r2 = r0.getActivityIndex(r2)
                androidx.appcompat.widget.ActivityChooserView r0 = r1.this$0
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r0.mAdapter
                androidx.appcompat.widget.ActivityChooserModel r0 = r0.getDataModel()
                android.content.Intent r2 = r0.chooseActivity(r2)
                if (r2 == 0) goto L53
                r0 = 524288(0x80000, float:7.34684E-40)
                r2.addFlags(r0)
                androidx.appcompat.widget.ActivityChooserView r0 = r1.this$0
                android.content.Context r0 = r0.getContext()
                r0.startActivity(r2)
                goto L53
            L41:
                androidx.appcompat.widget.ActivityChooserView r0 = r1.this$0
                android.widget.FrameLayout r0 = r0.mExpandActivityOverflowButton
                if (r2 != r0) goto L54
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                r0 = 0
                r2.mIsSelectingDefaultActivity = r0
                androidx.appcompat.widget.ActivityChooserView r2 = r1.this$0
                int r0 = r2.mInitialActivityCount
                r2.showPopupUnchecked(r0)
            L53:
                return
            L54:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                r2.<init>()
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.Callbacks.onClick(android.view.View):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(android.view.View r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.appcompat.widget.ActivityChooserView r0 = r2.this$0
                android.widget.FrameLayout r0 = r0.mDefaultActivityButton
                if (r3 != r0) goto L22
                androidx.appcompat.widget.ActivityChooserView r3 = r2.this$0
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r3 = r3.mAdapter
                int r3 = r3.getCount()
                r0 = 1
                if (r3 <= 0) goto L21
                androidx.appcompat.widget.ActivityChooserView r3 = r2.this$0
                r3.mIsSelectingDefaultActivity = r0
                androidx.appcompat.widget.ActivityChooserView r3 = r2.this$0
                int r1 = r3.mInitialActivityCount
                r3.showPopupUnchecked(r1)
            L21:
                return r0
            L22:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                r3.<init>()
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.Callbacks.onLongClick(android.view.View):boolean");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r2.notifyOnDismissListener()
                androidx.appcompat.widget.ActivityChooserView r0 = r2.this$0
                androidx.core.view.ActionProvider r0 = r0.mProvider
                if (r0 == 0) goto L16
                androidx.appcompat.widget.ActivityChooserView r0 = r2.this$0
                androidx.core.view.ActionProvider r0 = r0.mProvider
                r1 = 0
                r0.subUiVisibilityChanged(r1)
            L16:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.Callbacks.onDismiss():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        private void notifyOnDismissListener() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.appcompat.widget.ActivityChooserView r0 = r1.this$0
                android.widget.PopupWindow$OnDismissListener r0 = r0.mOnDismissListener
                if (r0 == 0) goto L12
                androidx.appcompat.widget.ActivityChooserView r0 = r1.this$0
                android.widget.PopupWindow$OnDismissListener r0 = r0.mOnDismissListener
                r0.onDismiss()
            L12:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.Callbacks.notifyOnDismissListener():void");
        }
    }

    private class ActivityChooserViewAdapter extends BaseAdapter {
        private static final int ITEM_VIEW_TYPE_ACTIVITY = 0;
        private static final int ITEM_VIEW_TYPE_COUNT = 3;
        private static final int ITEM_VIEW_TYPE_FOOTER = 1;
        public static final int MAX_ACTIVITY_COUNT_DEFAULT = 4;
        public static final int MAX_ACTIVITY_COUNT_UNLIMITED = Integer.MAX_VALUE;
        private ActivityChooserModel mDataModel;
        private boolean mHighlightDefaultActivity;
        private int mMaxActivityCount;
        private boolean mShowDefaultActivity;
        private boolean mShowFooterView;
        final /* synthetic */ ActivityChooserView this$0;

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.Adapter
        public long getItemId(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                long r0 = (long) r3
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getItemId(int):long");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r0 = 3
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getViewTypeCount():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        ActivityChooserViewAdapter(androidx.appcompat.widget.ActivityChooserView r2) {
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
                r2 = 4
                r1.mMaxActivityCount = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.<init>(androidx.appcompat.widget.ActivityChooserView):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setDataModel(androidx.appcompat.widget.ActivityChooserModel r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.appcompat.widget.ActivityChooserView r0 = r2.this$0
                androidx.appcompat.widget.ActivityChooserView$ActivityChooserViewAdapter r0 = r0.mAdapter
                androidx.appcompat.widget.ActivityChooserModel r0 = r0.getDataModel()
                if (r0 == 0) goto L1e
                androidx.appcompat.widget.ActivityChooserView r1 = r2.this$0
                boolean r1 = r1.isShown()
                if (r1 == 0) goto L1e
                androidx.appcompat.widget.ActivityChooserView r1 = r2.this$0
                android.database.DataSetObserver r1 = r1.mModelDataSetObserver
                r0.unregisterObserver(r1)
            L1e:
                r2.mDataModel = r3
                if (r3 == 0) goto L31
                androidx.appcompat.widget.ActivityChooserView r0 = r2.this$0
                boolean r0 = r0.isShown()
                if (r0 == 0) goto L31
                androidx.appcompat.widget.ActivityChooserView r0 = r2.this$0
                android.database.DataSetObserver r0 = r0.mModelDataSetObserver
                r3.registerObserver(r0)
            L31:
                r2.notifyDataSetChanged()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.setDataModel(androidx.appcompat.widget.ActivityChooserModel):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int r3) {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r2.mShowFooterView
                if (r0 == 0) goto L12
                int r0 = r2.getCount()
                r1 = 1
                int r0 = r0 - r1
                if (r3 != r0) goto L12
                return r1
            L12:
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getItemViewType(int):int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.Adapter
        public int getCount() {
            /*
                r2 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.appcompat.widget.ActivityChooserModel r0 = r2.mDataModel
                int r0 = r0.getActivityCount()
                boolean r1 = r2.mShowDefaultActivity
                if (r1 != 0) goto L19
                androidx.appcompat.widget.ActivityChooserModel r1 = r2.mDataModel
                android.content.pm.ResolveInfo r1 = r1.getDefaultActivity()
                if (r1 == 0) goto L19
                int r0 = r0 + (-1)
            L19:
                int r1 = r2.mMaxActivityCount
                int r0 = java.lang.Math.min(r0, r1)
                boolean r1 = r2.mShowFooterView
                if (r1 == 0) goto L25
                int r0 = r0 + 1
            L25:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getCount():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.Adapter
        public java.lang.Object getItem(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.getItemViewType(r2)
                if (r0 == 0) goto L16
                r2 = 1
                if (r0 != r2) goto L10
                r2 = 0
                return r2
            L10:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                r2.<init>()
                throw r2
            L16:
                boolean r0 = r1.mShowDefaultActivity
                if (r0 != 0) goto L24
                androidx.appcompat.widget.ActivityChooserModel r0 = r1.mDataModel
                android.content.pm.ResolveInfo r0 = r0.getDefaultActivity()
                if (r0 == 0) goto L24
                int r2 = r2 + 1
            L24:
                androidx.appcompat.widget.ActivityChooserModel r0 = r1.mDataModel
                android.content.pm.ResolveInfo r2 = r0.getActivity(r2)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getItem(int):java.lang.Object");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        @Override // android.widget.Adapter
        public android.view.View getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
            /*
                r5 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r5.getItemViewType(r6)
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L48
                if (r0 != r2) goto L42
                if (r7 == 0) goto L17
                int r6 = r7.getId()
                if (r6 == r2) goto L41
            L17:
                androidx.appcompat.widget.ActivityChooserView r6 = r5.this$0
                android.content.Context r6 = r6.getContext()
                android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
                int r7 = androidx.appcompat.R.layout.abc_activity_chooser_view_list_item
                android.view.View r7 = r6.inflate(r7, r8, r1)
                r7.setId(r2)
                int r6 = androidx.appcompat.R.id.title
                android.view.View r6 = r7.findViewById(r6)
                android.widget.TextView r6 = (android.widget.TextView) r6
                androidx.appcompat.widget.ActivityChooserView r8 = r5.this$0
                android.content.Context r8 = r8.getContext()
                int r0 = androidx.appcompat.R.string.abc_activity_chooser_view_see_all
                java.lang.String r8 = r8.getString(r0)
                r6.setText(r8)
            L41:
                return r7
            L42:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                r6.<init>()
                throw r6
            L48:
                if (r7 == 0) goto L52
                int r0 = r7.getId()
                int r3 = androidx.appcompat.R.id.list_item
                if (r0 == r3) goto L62
            L52:
                androidx.appcompat.widget.ActivityChooserView r7 = r5.this$0
                android.content.Context r7 = r7.getContext()
                android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
                int r0 = androidx.appcompat.R.layout.abc_activity_chooser_view_list_item
                android.view.View r7 = r7.inflate(r0, r8, r1)
            L62:
                androidx.appcompat.widget.ActivityChooserView r8 = r5.this$0
                android.content.Context r8 = r8.getContext()
                android.content.pm.PackageManager r8 = r8.getPackageManager()
                int r0 = androidx.appcompat.R.id.icon
                android.view.View r0 = r7.findViewById(r0)
                android.widget.ImageView r0 = (android.widget.ImageView) r0
                java.lang.Object r3 = r5.getItem(r6)
                android.content.pm.ResolveInfo r3 = (android.content.pm.ResolveInfo) r3
                android.graphics.drawable.Drawable r4 = r3.loadIcon(r8)
                r0.setImageDrawable(r4)
                int r0 = androidx.appcompat.R.id.title
                android.view.View r0 = r7.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                java.lang.CharSequence r8 = r3.loadLabel(r8)
                r0.setText(r8)
                boolean r8 = r5.mShowDefaultActivity
                if (r8 == 0) goto L9e
                if (r6 != 0) goto L9e
                boolean r6 = r5.mHighlightDefaultActivity
                if (r6 == 0) goto L9e
                r7.setActivated(r2)
                goto La1
            L9e:
                r7.setActivated(r1)
            La1:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int measureContentWidth() {
            /*
                r9 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r9.mMaxActivityCount
                r1 = 2147483647(0x7fffffff, float:NaN)
                r9.mMaxActivityCount = r1
                r1 = 0
                int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
                int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)
                int r4 = r9.getCount()
                r5 = 0
                r6 = r1
                r7 = r5
            L1c:
                if (r1 >= r4) goto L30
                android.view.View r7 = r9.getView(r1, r7, r5)
                r7.measure(r2, r3)
                int r8 = r7.getMeasuredWidth()
                int r6 = java.lang.Math.max(r6, r8)
                int r1 = r1 + 1
                goto L1c
            L30:
                r9.mMaxActivityCount = r0
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.measureContentWidth():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setMaxActivityCount(int r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                int r0 = r1.mMaxActivityCount
                if (r0 == r2) goto Le
                r1.mMaxActivityCount = r2
                r1.notifyDataSetChanged()
            Le:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.setMaxActivityCount(int):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public android.content.pm.ResolveInfo getDefaultActivity() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.appcompat.widget.ActivityChooserModel r0 = r1.mDataModel
                android.content.pm.ResolveInfo r0 = r0.getDefaultActivity()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getDefaultActivity():android.content.pm.ResolveInfo");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setShowFooterView(boolean r2) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mShowFooterView
                if (r0 == r2) goto Le
                r1.mShowFooterView = r2
                r1.notifyDataSetChanged()
            Le:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.setShowFooterView(boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getActivityCount() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.appcompat.widget.ActivityChooserModel r0 = r1.mDataModel
                int r0 = r0.getActivityCount()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getActivityCount():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public int getHistorySize() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.appcompat.widget.ActivityChooserModel r0 = r1.mDataModel
                int r0 = r0.getHistorySize()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getHistorySize():int");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public androidx.appcompat.widget.ActivityChooserModel getDataModel() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                androidx.appcompat.widget.ActivityChooserModel r0 = r1.mDataModel
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getDataModel():androidx.appcompat.widget.ActivityChooserModel");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public void setShowDefaultActivity(boolean r2, boolean r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mShowDefaultActivity
                if (r0 != r2) goto Ld
                boolean r0 = r1.mHighlightDefaultActivity
                if (r0 == r3) goto L14
            Ld:
                r1.mShowDefaultActivity = r2
                r1.mHighlightDefaultActivity = r3
                r1.notifyDataSetChanged()
            L14:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.setShowDefaultActivity(boolean, boolean):void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public boolean getShowDefaultActivity() {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                boolean r0 = r1.mShowDefaultActivity
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.ActivityChooserViewAdapter.getShowDefaultActivity():boolean");
        }
    }

    public static class InnerLayout extends LinearLayout {
        private static final int[] TINT_ATTRS;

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
                r0 = 16842964(0x10100d4, float:2.3694152E-38)
                int[] r0 = new int[]{r0}
                androidx.appcompat.widget.ActivityChooserView.InnerLayout.TINT_ATTRS = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.InnerLayout.<clinit>():void");
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
            	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
            	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
            */
        public InnerLayout(android.content.Context r2, android.util.AttributeSet r3) {
            /*
                r1 = this;
                goto L5
            L1:
                r0 = 1
                if (r0 == 0) goto L1
                goto L5
            L5:
                r1.<init>(r2, r3)
                int[] r0 = androidx.appcompat.widget.ActivityChooserView.InnerLayout.TINT_ATTRS
                androidx.appcompat.widget.TintTypedArray r2 = androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(r2, r3, r0)
                r3 = 0
                android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
                r1.setBackgroundDrawable(r3)
                r2.recycle()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActivityChooserView.InnerLayout.<init>(android.content.Context, android.util.AttributeSet):void");
        }
    }
}
