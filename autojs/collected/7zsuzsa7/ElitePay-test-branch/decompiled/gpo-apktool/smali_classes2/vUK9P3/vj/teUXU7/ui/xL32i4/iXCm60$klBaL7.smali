.class LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;
.super Landroid/os/CountDownTimer;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "klBaL7"
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;JJ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    invoke-direct {p0, p2, p3, p4, p5}, Landroid/os/CountDownTimer;-><init>(JJ)V

    return-void
.end method


# virtual methods
.method public onFinish()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;)Landroid/widget/TextView;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    const v2, 0x7f1100ee

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method public onTick(J)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;)Landroid/widget/TextView;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050027

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;)Landroid/widget/TextView;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    const v3, 0x7f1100ee

    invoke-virtual {v2, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeX7"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-wide/16 v2, 0x3e8

    div-long/2addr p1, v2

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string p2, "DDeX8"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method
