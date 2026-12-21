.class LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->k6daI5()V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$000(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)Z

    move-result v0

    const-string v1, "DDLa"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "DDLS"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->format(Ljava/lang/String;)Ljava/text/DecimalFormat;

    move-result-object v4

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, Ljava/text/DecimalFormat;->format(D)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {v4}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$100(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)F

    move-result v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->format(Ljava/lang/String;)Ljava/text/DecimalFormat;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {v4}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$100(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)F

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Ljava/text/DecimalFormat;->format(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "DDLu"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->format(Ljava/lang/String;)Ljava/text/DecimalFormat;

    move-result-object v4

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, Ljava/text/DecimalFormat;->format(D)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {v4}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$100(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)F

    move-result v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->format(Ljava/lang/String;)Ljava/text/DecimalFormat;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {v4}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$100(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)F

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Ljava/text/DecimalFormat;->format(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_1
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    move-result p1

    const/high16 v0, 0x3f800000    # 1.0f

    cmpl-float p1, p1, v0

    if-ltz p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    const/4 v0, 0x0

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$202(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;I)I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$300(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

    move-result-object p1

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$1;->this$0:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-static {p1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->access$300(LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;

    move-result-object p1

    invoke-interface {p1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9$dsgmJ3;->onEndFinish()V

    :cond_3
    return-void
.end method
