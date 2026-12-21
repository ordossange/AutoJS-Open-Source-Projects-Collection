.class LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->clear()V

    const/4 p1, 0x0

    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge p1, v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/HashMap;

    move-result-object v0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/HashMap;

    move-result-object v2

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeZC"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1$2;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;->access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/vK3Rz1;)Ljava/util/List;

    move-result-object v0

    const-string v1, "DDeZ3"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lorg/apache/commons/lang3/StringUtils;->join(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;->deleteMessage(Ljava/lang/String;)V

    :cond_3
    return-void
.end method
