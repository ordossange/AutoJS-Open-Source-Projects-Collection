.class LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->createAnimators()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

.field final synthetic val$index:I


# direct methods
.method constructor <init>(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7$1;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    iput p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7$1;->val$index:I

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
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7$1;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->access$000(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;)[F

    move-result-object v0

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7$1;->val$index:I

    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    aput p1, v0, v1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7$1;->this$0:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->postInvalidate()V

    return-void
.end method
