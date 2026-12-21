.class LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$2;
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/bluetooth/BluetoothDevice;

    sput-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->dd:Landroid/bluetooth/BluetoothDevice;

    new-instance p2, Landroid/content/Intent;

    invoke-direct {p2}, Landroid/content/Intent;-><init>()V

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    const-class p4, LvUK9P3/vj/teUXU7/ui/xL32i4/ckqgA8;

    invoke-virtual {p2, p3, p4}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-static {p3}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;)[B

    move-result-object p3

    const-string p4, "DDeq7"

    invoke-static/range {p4 .. p4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2, p4, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;

    const-string p3, "DDeq8"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
