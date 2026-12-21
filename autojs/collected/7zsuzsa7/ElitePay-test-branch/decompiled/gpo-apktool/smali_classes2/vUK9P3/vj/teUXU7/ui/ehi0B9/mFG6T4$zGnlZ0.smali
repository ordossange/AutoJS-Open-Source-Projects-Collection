.class LvUK9P3/vj/teUXU7/ui/ehi0B9/mFG6T4$zGnlZ0;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/ehi0B9/mFG6T4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "zGnlZ0"
.end annotation


# instance fields
.field auto_tv:Landroid/widget/TextView;

.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/ehi0B9/mFG6T4;


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/ui/ehi0B9/mFG6T4;Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/mFG6T4$zGnlZ0;->this$0:LvUK9P3/vj/teUXU7/ui/ehi0B9/mFG6T4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const p1, 0x7f09007c

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/ehi0B9/mFG6T4$zGnlZ0;->auto_tv:Landroid/widget/TextView;

    return-void
.end method
