.class LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$1;
.super LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/dVOQ88;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->krqCB4()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/oSemz8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;


# direct methods
.method constructor <init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$1;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/dVOQ88;-><init>()V

    return-void
.end method


# virtual methods
.method protected onProgress(JJZ)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p5, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$1;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-static {p5}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->access$000(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;

    move-result-object p5

    const-wide/16 v0, 0x64

    mul-long/2addr p1, v0

    div-long/2addr p1, p3

    long-to-int p1, p1

    invoke-interface {p5, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;->onProgress(I)V

    return-void
.end method
