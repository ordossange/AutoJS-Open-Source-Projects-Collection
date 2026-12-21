.class LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04$1;
.super Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->dzBDh8()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;

    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;-><init>()V

    return-void
.end method


# virtual methods
.method public onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;->onScrollStateChanged(Landroidx/recyclerview/widget/RecyclerView;I)V

    const/4 p1, 0x1

    if-ne p2, p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->syncViewPromotion()V

    :cond_1
    return-void
.end method
