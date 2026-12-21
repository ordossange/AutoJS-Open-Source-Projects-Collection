.class LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->hX6h53(IIF)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

.field final synthetic val$dragRate:F

.field final synthetic val$duration:I


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;FI)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->val$dragRate:F

    iput p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->val$duration:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mSpinner:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v2, v2, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->mFooterHeight:I

    int-to-float v2, v2

    iget v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->val$dragRate:F

    mul-float/2addr v2, v3

    float-to-int v2, v2

    neg-int v2, v2

    filled-new-array {v1, v2}, [I

    move-result-object v1

    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    move-result-object v1

    iput-object v1, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->val$duration:I

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    new-instance v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$1;

    invoke-direct {v1, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    new-instance v1, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;

    invoke-direct {v1, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12$2;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3$12;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, v0, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->reboundAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method
