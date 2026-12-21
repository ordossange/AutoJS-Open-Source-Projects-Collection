.class LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$6;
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;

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

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;

    sget-object p2, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$qCNPp4;->PrBarangayZipcode:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$qCNPp4;

    invoke-static {p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$qCNPp4;)V

    :try_start_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0$6;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;->prCityList:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;->getCityMunicipality()Ljava/lang/String;

    move-result-object p2

    const/4 p3, 0x1

    invoke-virtual {p1, p3, p2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lQhwE1;->getBarangayZipcode(ZLjava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "DDeVH"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Error;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "DDeVK"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_1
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
