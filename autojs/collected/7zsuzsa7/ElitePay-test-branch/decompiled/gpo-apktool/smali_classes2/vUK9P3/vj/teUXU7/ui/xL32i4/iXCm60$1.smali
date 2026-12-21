.class LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/vj/teUXU7/daLbx7/niLDX5$tAnt95;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->lNRRb5()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onInput()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->btnNext:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f0700e2

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackgroundResource(I)V

    return-void
.end method

.method public onSucess(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->btnNext:Landroid/widget/TextView;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->btnNext:Landroid/widget/TextView;

    const v0, 0x7f0700e0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setBackgroundResource(I)V

    return-void
.end method
