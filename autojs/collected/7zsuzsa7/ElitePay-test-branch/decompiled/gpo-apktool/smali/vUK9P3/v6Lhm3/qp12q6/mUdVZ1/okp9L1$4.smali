.class LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$4;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;


# direct methods
.method constructor <init>(LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x4

    if-ne p2, p1, :cond_1

    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-virtual {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->isShowing()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1$4;->this$0:LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;

    invoke-virtual {p1}, LvUK9P3/v6Lhm3/qp12q6/mUdVZ1/okp9L1;->dismiss()V

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method
