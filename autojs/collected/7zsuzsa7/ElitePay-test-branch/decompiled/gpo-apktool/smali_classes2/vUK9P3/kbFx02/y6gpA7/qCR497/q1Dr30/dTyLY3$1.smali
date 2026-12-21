.class final LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3$1;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/google/android/material/appbar/AppBarLayout$OnOffsetChangedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3;->a4MmM0(Landroid/view/ViewGroup;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$listener:LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;

.field final synthetic val$refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3$1;->val$listener:LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3$1;->val$refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onOffsetChanged(Lcom/google/android/material/appbar/AppBarLayout;I)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3$1;->val$listener:LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ltz p2, :cond_1

    move v3, v1

    goto :goto_1

    :cond_1
    move v3, v2

    :goto_1
    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/dTyLY3$1;->val$refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;

    invoke-interface {v4}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;->isEnableLoadMore()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {p1}, Lcom/google/android/material/appbar/AppBarLayout;->getTotalScrollRange()I

    move-result p1

    add-int/2addr p1, p2

    if-gtz p1, :cond_2

    goto :goto_2

    :cond_2
    move v1, v2

    :goto_2
    invoke-interface {v0, v3, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/qM8Ek4;->update(ZZ)V

    return-void
.end method
