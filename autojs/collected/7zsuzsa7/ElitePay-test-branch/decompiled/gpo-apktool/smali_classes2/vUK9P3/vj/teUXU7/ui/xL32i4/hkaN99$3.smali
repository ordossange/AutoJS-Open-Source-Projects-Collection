.class LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->uvleZ5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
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
    :try_start_0
    const-class p1, Landroid/bluetooth/BluetoothDevice;

    const-string p2, "createBond"

    const/4 p4, 0x0

    new-array p5, p4, [Ljava/lang/Class;

    invoke-static {p1, p2, p5}, Lucu082/y1W6L6/hAAsG3;->getMethod(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    new-array p4, p4, [Ljava/lang/Object;

    invoke-virtual {p1, p2, p4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Ljava/util/ArrayList;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/bluetooth/BluetoothDevice;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$3;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    const-string p2, "DDeqb"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->sF5qg6(Ljava/lang/String;)V

    :goto_1
    return-void
.end method
