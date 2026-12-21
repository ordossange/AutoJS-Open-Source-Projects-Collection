.class LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->showInfoDialog(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;


# direct methods
.method constructor <init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$3;->this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$3;->this$0:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->dismissDialog()Z

    return-void
.end method
