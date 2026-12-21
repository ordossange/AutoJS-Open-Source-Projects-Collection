.class public LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/hWBz99;
.super LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3, p4}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public onInitialized(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->onInitialized(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;II)V

    invoke-interface {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->getRefreshLayout()LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    move-result-object p1

    const/4 p2, 0x0

    invoke-interface {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;->setEnableAutoLoadMore(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    return-void
.end method

.method public setNoMoreData(Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    return p1
.end method
