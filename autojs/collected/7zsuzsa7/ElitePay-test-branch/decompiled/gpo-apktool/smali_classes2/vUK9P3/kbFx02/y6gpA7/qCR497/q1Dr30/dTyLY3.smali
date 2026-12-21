.class public LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3;
.super Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static a4MmM0(Landroid/view/ViewGroup;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_1
    if-ltz v0, :cond_2

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    instance-of v2, v1, Lcom/google/android/material/appbar/AppBarLayout;

    if-eqz v2, :cond_1

    check-cast v1, Lcom/google/android/material/appbar/AppBarLayout;

    new-instance v2, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3$1;

    invoke-direct {v2, p2, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V

    invoke-virtual {v1, v2}, Lcom/google/android/material/appbar/AppBarLayout;->addOnOffsetChangedListener(Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;)V

    :cond_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_2
    return-void
.end method

.method public static tOOG84(Landroid/view/View;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    instance-of v0, p0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    if-eqz v0, :cond_1

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->getRefreshLayout()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;->setEnableNestedScroll(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    check-cast p0, Landroid/view/ViewGroup;

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->getRefreshLayout()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    move-result-object p1

    invoke-static {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3;->a4MmM0(Landroid/view/ViewGroup;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_1
    return-void
.end method
