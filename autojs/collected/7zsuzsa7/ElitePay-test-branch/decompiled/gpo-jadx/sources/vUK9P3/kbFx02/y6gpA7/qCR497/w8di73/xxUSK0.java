package vUK9P3.kbFx02.y6gpA7.qCR497.w8di73;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public interface xxUSK0 {
    boolean b0hnV8();

    void fling(int i);

    boolean g1SXb2();

    ViewGroup.LayoutParams getLayoutParams();

    int getMeasuredHeight();

    int getMeasuredWidth();

    View getScrollableView();

    View getView();

    void layout(int i, int i2, int i3, int i4);

    void measure(int i, int i2);

    void moveSpinner(int i);

    void onActionDown(MotionEvent motionEvent);

    void onActionUpOrCancel();

    void onInitialHeaderAndFooter(int i, int i2);

    ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i);

    void setEnableLoadMoreWhenContentNotFull(boolean z);

    void setScrollBoundaryDecider(rDkYS9 rdkys9);

    void setUpComponent(tbT9E9 tbt9e9, View view, View view2);
}
