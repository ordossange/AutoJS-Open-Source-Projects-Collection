package org.shanling.richauto.theme.widget;

import android.content.Context;
import android.util.AttributeSet;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import org.shanling.richauto.theme.ThemeColor;
import org.shanling.richauto.theme.ThemeColorManager;
import org.shanling.richauto.theme.ThemeColorMutable;
import org.shanling.richauto.util.ColorUtils;
import org.shanling.richauto.R;

/**
 * Created by Stardust on Jan 23, 2018.
 */
public class ThemeColorSwipeRefreshLayout extends SwipeRefreshLayout implements ThemeColorMutable {

    public ThemeColorSwipeRefreshLayout(Context context) {
        super(context);
        init();
    }

    public ThemeColorSwipeRefreshLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        ThemeColorManager.add(this);
        setProgressBackgroundColorSchemeResource(R.color.swipe_refresh_background);
    }

    @Override
    public void setThemeColor(ThemeColor themeColor) {
        int backgroundColor = getContext().getColor(R.color.swipe_refresh_background);
        int adjustedColor = ColorUtils.adjustColorForContrast(backgroundColor, themeColor.colorPrimary, 2.3);
        setColorSchemeColors(adjustedColor);
    }

}
