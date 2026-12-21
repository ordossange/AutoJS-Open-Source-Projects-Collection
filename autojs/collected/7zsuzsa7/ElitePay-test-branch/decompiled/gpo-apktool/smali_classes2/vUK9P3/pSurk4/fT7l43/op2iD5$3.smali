.class LvUK9P3/pSurk4/fT7l43/op2iD5$3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/pSurk4/fT7l43/op2iD5;->lM64q9(IILjava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/pSurk4/fT7l43/op2iD5;


# direct methods
.method constructor <init>(LvUK9P3/pSurk4/fT7l43/op2iD5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$3;->this$0:LvUK9P3/pSurk4/fT7l43/op2iD5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/op2iD5$3;->this$0:LvUK9P3/pSurk4/fT7l43/op2iD5;

    invoke-static {v0}, LvUK9P3/pSurk4/fT7l43/op2iD5;->access$100(LvUK9P3/pSurk4/fT7l43/op2iD5;)Landroid/widget/ProgressBar;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setSecondaryProgress(I)V

    return-void
.end method
