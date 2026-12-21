package com.securitycenter.systemhelper.theme.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;

import com.securitycenter.systemhelper.theme.ThemeColor;
import com.securitycenter.systemhelper.theme.ThemeColorManager;
import com.securitycenter.systemhelper.theme.ThemeColorMutable;
import com.securitycenter.systemhelper.theme.internal.ScrollingViewEdgeGlowColorHelper;

/**
 * Created by Stardust on Aug 14, 2016.
 */
public class ThemeColorScrollView extends ScrollView implements ThemeColorMutable {

    private int mFadingEdgeColor;

    public ThemeColorScrollView(Context context) {
        super(context);
        init();
    }

    public ThemeColorScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public ThemeColorScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    public ThemeColorScrollView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init();
    }

    private void init() {
        mFadingEdgeColor = super.getSolidColor();
        ThemeColorManager.add(this);
    }

    public int getSolidColor() {
        return mFadingEdgeColor;
    }

    @Override
    public void setThemeColor(ThemeColor color) {
        mFadingEdgeColor = color.colorPrimary;
        ScrollingViewEdgeGlowColorHelper.setEdgeGlowColor(this, mFadingEdgeColor);
        invalidate();
    }
}
