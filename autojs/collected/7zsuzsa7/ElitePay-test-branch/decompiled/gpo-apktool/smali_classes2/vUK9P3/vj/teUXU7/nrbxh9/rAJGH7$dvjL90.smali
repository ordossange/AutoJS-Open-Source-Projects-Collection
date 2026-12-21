.class public LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;
.super Landroidx/recyclerview/widget/RecyclerView$ViewHolder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "dvjL90"
.end annotation


# instance fields
.field delete:Landroid/widget/ImageView;

.field public et_phone:Landroid/widget/EditText;

.field root:Landroid/widget/RelativeLayout;

.field final synthetic this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->this$0:LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7;

    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    const p1, 0x7f0900f0

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->delete:Landroid/widget/ImageView;

    const p1, 0x7f090151

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/EditText;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->et_phone:Landroid/widget/EditText;

    const p1, 0x7f090484

    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/RelativeLayout;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/nrbxh9/rAJGH7$dvjL90;->root:Landroid/widget/RelativeLayout;

    return-void
.end method
