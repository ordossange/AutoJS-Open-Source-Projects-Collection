.class LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$dvjL90;
.super Landroidx/recyclerview/widget/RecyclerView$ViewHolder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "dvjL90"
.end annotation


# instance fields
.field delete:Landroid/widget/ImageView;

.field final synthetic this$0:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$dvjL90;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6;

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    const p1, 0x7f0900f0

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/vM2Po6$dvjL90;->delete:Landroid/widget/ImageView;

    return-void
.end method
