.class LvUK9P3/tRH2F4/cqs4C8/lzTRU6$ezEzv0;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/animation/TypeEvaluator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/tRH2F4/cqs4C8/lzTRU6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "ezEzv0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/animation/TypeEvaluator<",
        "LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;


# direct methods
.method constructor <init>(LvUK9P3/tRH2F4/cqs4C8/lzTRU6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$ezEzv0;->this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p2, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;

    check-cast p3, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;

    invoke-virtual {p0, p1, p2, p3}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$ezEzv0;->evaluate(FLvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;)LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;

    move-result-object p1

    return-object p1
.end method

.method public evaluate(FLvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;)LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p2, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;->left:F

    iget v1, p3, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;->left:F

    iget v2, p2, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;->left:F

    sub-float/2addr v1, v2

    mul-float/2addr v1, p1

    add-float/2addr v0, v1

    iget v1, p2, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;->right:F

    iget p3, p3, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;->right:F

    iget p2, p2, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;->right:F

    sub-float/2addr p3, p2

    mul-float/2addr p1, p3

    add-float/2addr v1, p1

    new-instance p1, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;

    iget-object p2, p0, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$ezEzv0;->this$0:LvUK9P3/tRH2F4/cqs4C8/lzTRU6;

    invoke-direct {p1, p2}, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;-><init>(LvUK9P3/tRH2F4/cqs4C8/lzTRU6;)V

    iput v0, p1, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;->left:F

    iput v1, p1, LvUK9P3/tRH2F4/cqs4C8/lzTRU6$kQiPk4;->right:F

    return-object p1
.end method
