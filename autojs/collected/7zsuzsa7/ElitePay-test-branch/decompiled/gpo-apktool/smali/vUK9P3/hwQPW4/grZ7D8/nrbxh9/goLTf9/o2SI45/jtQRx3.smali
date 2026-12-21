.class public final LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/jtQRx3;
.super LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;-><init>()V

    return-void
.end method


# virtual methods
.method public getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/hwQPW4/grZ7D8/R$layout;->quick_view_load_more:I

    return v0
.end method

.method protected getLoadEndViewId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/hwQPW4/grZ7D8/R$id;->load_more_load_end_view:I

    return v0
.end method

.method protected getLoadFailViewId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/hwQPW4/grZ7D8/R$id;->load_more_load_fail_view:I

    return v0
.end method

.method protected getLoadingViewId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/hwQPW4/grZ7D8/R$id;->load_more_loading_view:I

    return v0
.end method
