.class final LvUK9P3/pSurk4/fT7l43/ebsBq9$2;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/pSurk4/fT7l43/ebsBq9;->pFpp51(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->access$000()LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->access$000()LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;

    move-result-object p1

    iget-boolean p1, p1, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->canceledOnTouchOutside:Z

    if-eqz p1, :cond_1

    invoke-static {}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->eVsxl4()V

    :cond_1
    return-void
.end method
