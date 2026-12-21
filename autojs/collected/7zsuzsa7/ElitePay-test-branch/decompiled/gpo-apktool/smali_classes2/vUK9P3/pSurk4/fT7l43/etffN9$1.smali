.class final LvUK9P3/pSurk4/fT7l43/etffN9$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/pSurk4/fT7l43/etffN9;->show(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$config:LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;

.field final synthetic val$duration:I

.field final synthetic val$message:Ljava/lang/CharSequence;


# direct methods
.method constructor <init>(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Ljava/lang/CharSequence;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/etffN9$1;->val$config:LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;

    iput-object p2, p0, LvUK9P3/pSurk4/fT7l43/etffN9$1;->val$message:Ljava/lang/CharSequence;

    iput p3, p0, LvUK9P3/pSurk4/fT7l43/etffN9$1;->val$duration:I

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
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/etffN9$1;->val$config:LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;

    invoke-static {}, LvUK9P3/pSurk4/fT7l43/etffN9;->access$000()Landroid/content/Context;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/pSurk4/fT7l43/etffN9$1;->val$message:Ljava/lang/CharSequence;

    iget v3, p0, LvUK9P3/pSurk4/fT7l43/etffN9$1;->val$duration:I

    invoke-static {v0, v1, v2, v3}, LvUK9P3/pSurk4/fT7l43/etffN9;->access$100(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method
