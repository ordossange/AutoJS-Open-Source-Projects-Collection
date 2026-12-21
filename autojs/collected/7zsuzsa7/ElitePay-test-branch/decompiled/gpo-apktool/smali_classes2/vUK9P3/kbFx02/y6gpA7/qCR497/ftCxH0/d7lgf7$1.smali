.class LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->findScrollableView(Landroid/view/View;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7$1;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public update(ZZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7$1;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;

    iput-boolean p1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mEnableRefresh:Z

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7$1;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;

    iput-boolean p2, p1, LvUK9P3/kbFx02/y6gpA7/qCR497/ftCxH0/d7lgf7;->mEnableLoadMore:Z

    return-void
.end method
