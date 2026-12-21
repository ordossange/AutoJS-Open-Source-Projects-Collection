.class LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->dzBDh8()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;


# direct methods
.method constructor <init>(LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$1;->this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;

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
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$1;->this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->dismiss()V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31$1;->this$0:LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;->access$000(LvUK9P3/cpB543/pWL1t3/ieuHR3/zMkD31;)Landroid/content/Context;

    move-result-object p1

    check-cast p1, Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method
