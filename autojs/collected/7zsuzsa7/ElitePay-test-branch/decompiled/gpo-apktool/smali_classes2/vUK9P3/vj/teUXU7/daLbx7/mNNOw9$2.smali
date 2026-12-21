.class LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->gcbwp9()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;


# direct methods
.method constructor <init>(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    move-result p1

    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float p1, p1, v0

    if-ltz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$202(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;I)I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$300(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$2;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$300(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;->onEndFinish()V

    :cond_1
    return-void
.end method
