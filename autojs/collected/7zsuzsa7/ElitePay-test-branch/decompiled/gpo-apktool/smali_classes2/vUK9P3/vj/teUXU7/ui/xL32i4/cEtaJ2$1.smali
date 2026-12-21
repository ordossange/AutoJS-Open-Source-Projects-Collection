.class LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/media/MediaPlayer$OnCompletionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->dzBDh8()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCompletion(Landroid/media/MediaPlayer;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->btnNext:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f0700e0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setBackground(Landroid/graphics/drawable/Drawable;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$1;->this$0:LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->btnNext:Landroid/widget/TextView;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setEnabled(Z)V

    return-void
.end method
