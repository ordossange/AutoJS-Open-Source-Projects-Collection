.class LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;->vU1t54()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p3, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;

    sget-object p2, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$qCNPp4;->PeBarangayZipcode:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$qCNPp4;

    invoke-static {p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$qCNPp4;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;->peCityList:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;->getCityMunicipality()Ljava/lang/String;

    move-result-object p2

    const/4 p3, 0x0

    invoke-virtual {p1, p3, p2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;->getBarangayZipcode(ZLjava/lang/String;)V

    :cond_1
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
