.class LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;
.super Landroidx/recyclerview/widget/RecyclerView$ViewHolder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "dvjL90"
.end annotation


# instance fields
.field img_ad:Landroid/widget/ImageView;

.field final synthetic this$0:LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;

.field tv_more_info:Landroid/widget/TextView;

.field tv_title:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9;

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    const p1, 0x7f09064a

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;->tv_title:Landroid/widget/TextView;

    const p1, 0x7f0905f5

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;->tv_more_info:Landroid/widget/TextView;

    const p1, 0x7f0901aa

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/yrJlE9$dvjL90;->img_ad:Landroid/widget/ImageView;

    return-void
.end method
