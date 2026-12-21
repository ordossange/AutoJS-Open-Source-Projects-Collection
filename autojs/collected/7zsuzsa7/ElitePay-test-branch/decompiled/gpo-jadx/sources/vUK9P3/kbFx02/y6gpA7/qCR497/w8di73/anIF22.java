package vUK9P3.kbFx02.y6gpA7.qCR497.w8di73;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import vUK9P3.kbFx02.y6gpA7.qCR497.qkEr22.fQTiv1;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.ddwTi2;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.xocdz8;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zeMOV3;
import vUK9P3.kbFx02.y6gpA7.qCR497.tesxu8.zmHPS5;

/* JADX INFO: loaded from: classes2.dex */
public interface anIF22 {
    boolean autoRefresh();

    boolean autoRefresh(int i);

    boolean autoRefresh(int i, int i2, float f);

    anIF22 finishLoadMore();

    anIF22 finishLoadMore(int i);

    anIF22 finishLoadMore(int i, boolean z, boolean z2);

    anIF22 finishLoadMore(boolean z);

    anIF22 finishLoadMoreWithNoMoreData();

    @Deprecated
    anIF22 finishLoadmore();

    @Deprecated
    anIF22 finishLoadmore(int i);

    @Deprecated
    anIF22 finishLoadmore(boolean z);

    @Deprecated
    anIF22 finishLoadmoreWithNoMoreData();

    anIF22 finishRefresh();

    anIF22 finishRefresh(int i);

    anIF22 finishRefresh(int i, boolean z);

    anIF22 finishRefresh(boolean z);

    ViewGroup getLayout();

    tBaOJ1 getRefreshFooter();

    fsk3U7 getRefreshHeader();

    fQTiv1 getState();

    boolean hX6h53();

    boolean hX6h53(int i);

    boolean hX6h53(int i, int i2, float f);

    @Deprecated
    boolean isEnableAutoLoadMore();

    boolean isEnableLoadMore();

    @Deprecated
    boolean isEnableOverScrollBounce();

    @Deprecated
    boolean isEnablePureScrollMode();

    boolean isEnableRefresh();

    @Deprecated
    boolean isEnableScrollContentWhenLoaded();

    @Deprecated
    boolean isLoading();

    boolean isLoadmoreFinished();

    @Deprecated
    boolean isRefreshing();

    @Deprecated
    anIF22 resetNoMoreData();

    anIF22 setDisableContentWhenLoading(boolean z);

    anIF22 setDisableContentWhenRefresh(boolean z);

    anIF22 setDragRate(float f);

    anIF22 setEnableAutoLoadMore(boolean z);

    anIF22 setEnableClipFooterWhenFixedBehind(boolean z);

    anIF22 setEnableClipHeaderWhenFixedBehind(boolean z);

    anIF22 setEnableFooterFollowWhenLoadFinished(boolean z);

    anIF22 setEnableFooterTranslationContent(boolean z);

    anIF22 setEnableHeaderTranslationContent(boolean z);

    anIF22 setEnableLoadMore(boolean z);

    anIF22 setEnableLoadMoreWhenContentNotFull(boolean z);

    anIF22 setEnableNestedScroll(boolean z);

    anIF22 setEnableOverScrollBounce(boolean z);

    anIF22 setEnableOverScrollDrag(boolean z);

    anIF22 setEnablePureScrollMode(boolean z);

    anIF22 setEnableRefresh(boolean z);

    anIF22 setEnableScrollContentWhenLoaded(boolean z);

    anIF22 setEnableScrollContentWhenRefreshed(boolean z);

    anIF22 setFooterHeight(float f);

    anIF22 setFooterHeightPx(int i);

    anIF22 setFooterInsetStart(float f);

    anIF22 setFooterInsetStartPx(int i);

    anIF22 setFooterMaxDragRate(float f);

    anIF22 setFooterTriggerRate(float f);

    anIF22 setHeaderHeight(float f);

    anIF22 setHeaderHeightPx(int i);

    anIF22 setHeaderInsetStart(float f);

    anIF22 setHeaderInsetStartPx(int i);

    anIF22 setHeaderMaxDragRate(float f);

    anIF22 setHeaderTriggerRate(float f);

    @Deprecated
    anIF22 setLoadmoreFinished(boolean z);

    anIF22 setNoMoreData(boolean z);

    anIF22 setOnLoadMoreListener(xocdz8 xocdz8Var);

    @Deprecated
    anIF22 setOnLoadmoreListener(h2Nty4 h2nty4);

    anIF22 setOnMultiPurposeListener(ddwTi2 ddwti2);

    anIF22 setOnRefreshListener(zmHPS5 zmhps5);

    anIF22 setOnRefreshLoadMoreListener(zeMOV3 zemov3);

    @Deprecated
    anIF22 setOnRefreshLoadmoreListener(h3jWy9 h3jwy9);

    anIF22 setPrimaryColors(int... iArr);

    anIF22 setPrimaryColorsId(int... iArr);

    anIF22 setReboundDuration(int i);

    anIF22 setReboundInterpolator(Interpolator interpolator);

    anIF22 setRefreshContent(View view);

    anIF22 setRefreshContent(View view, int i, int i2);

    anIF22 setRefreshFooter(tBaOJ1 tbaoj1);

    anIF22 setRefreshFooter(tBaOJ1 tbaoj1, int i, int i2);

    anIF22 setRefreshHeader(fsk3U7 fsk3u7);

    anIF22 setRefreshHeader(fsk3U7 fsk3u7, int i, int i2);

    anIF22 setScrollBoundaryDecider(rDkYS9 rdkys9);
}
