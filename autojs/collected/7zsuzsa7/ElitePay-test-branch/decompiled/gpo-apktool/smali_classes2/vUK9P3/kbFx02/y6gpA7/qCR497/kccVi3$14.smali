.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$14;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zeMOV3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshLoadmoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/h3jWy9;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

.field final synthetic val$listener:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/h3jWy9;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/h3jWy9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$14;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$14;->val$listener:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/h3jWy9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLoadMore(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$14;->val$listener:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/h3jWy9;

    invoke-interface {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/h3jWy9;->onLoadmore(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V

    return-void
.end method

.method public onRefresh(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$14;->val$listener:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/h3jWy9;

    invoke-interface {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/h3jWy9;->onRefresh(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V

    return-void
.end method
