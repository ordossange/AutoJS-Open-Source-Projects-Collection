.class public abstract LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;
.super Ljava/lang/Object;


# static fields
.field public static final STATUS_DEFAULT:I = 0x1

.field public static final STATUS_END:I = 0x4

.field public static final STATUS_FAIL:I = 0x3

.field public static final STATUS_LOADING:I = 0x2


# instance fields
.field private mLoadMoreEndGone:Z

.field private mLoadMoreStatus:I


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

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->mLoadMoreStatus:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->mLoadMoreEndGone:Z

    return-void
.end method

.method private eeMwh6(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->getLoadFailViewId()I

    move-result v0

    invoke-virtual {p1, v0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setVisible(IZ)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    return-void
.end method

.method private j0X8W4(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->getLoadEndViewId()I

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1, v0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setVisible(IZ)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    :cond_1
    return-void
.end method

.method private jxFSq0(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->getLoadingViewId()I

    move-result v0

    invoke-virtual {p1, v0, p2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;->setVisible(IZ)LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;

    return-void
.end method


# virtual methods
.method public convert(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->mLoadMoreStatus:I

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_4

    const/4 v3, 0x2

    if-eq v0, v3, :cond_3

    const/4 v3, 0x3

    if-eq v0, v3, :cond_2

    const/4 v3, 0x4

    if-eq v0, v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->jxFSq0(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    invoke-direct {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->eeMwh6(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    invoke-direct {p0, p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->j0X8W4(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    goto :goto_1

    :cond_2
    invoke-direct {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->jxFSq0(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    invoke-direct {p0, p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->eeMwh6(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    invoke-direct {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->j0X8W4(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    goto :goto_1

    :cond_3
    invoke-direct {p0, p1, v1}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->jxFSq0(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    invoke-direct {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->eeMwh6(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    invoke-direct {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->j0X8W4(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    goto :goto_1

    :cond_4
    invoke-direct {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->jxFSq0(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    invoke-direct {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->eeMwh6(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    invoke-direct {p0, p1, v2}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->j0X8W4(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/mXlE88;Z)V

    :goto_1
    return-void
.end method

.method public abstract getLayoutId()I
.end method

.method protected abstract getLoadEndViewId()I
.end method

.method protected abstract getLoadFailViewId()I
.end method

.method public getLoadMoreStatus()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->mLoadMoreStatus:I

    return v0
.end method

.method protected abstract getLoadingViewId()I
.end method

.method public isLoadEndGone()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->mLoadMoreEndGone:Z

    return v0
.end method

.method public final isLoadEndMoreGone()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->getLoadEndViewId()I

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    iget-boolean v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->mLoadMoreEndGone:Z

    return v0
.end method

.method public final setLoadMoreEndGone(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->mLoadMoreEndGone:Z

    return-void
.end method

.method public setLoadMoreStatus(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/o2SI45/bzK0g1;->mLoadMoreStatus:I

    return-void
.end method
