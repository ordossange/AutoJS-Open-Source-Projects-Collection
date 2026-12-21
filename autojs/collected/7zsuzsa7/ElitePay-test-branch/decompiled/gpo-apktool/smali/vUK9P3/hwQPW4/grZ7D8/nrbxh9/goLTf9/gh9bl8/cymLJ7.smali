.class public LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/cymLJ7;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/nnTL08;


# static fields
.field private static final DEFAULT_SCALE_FROM:F = 0.5f


# instance fields
.field private final mFrom:F


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 v0, 0x3f000000    # 0.5f

    invoke-direct {p0, v0}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/cymLJ7;-><init>(F)V

    return-void
.end method

.method public constructor <init>(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/cymLJ7;->mFrom:F

    return-void
.end method


# virtual methods
.method public getAnimators(Landroid/view/View;)[Landroid/animation/Animator;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/cymLJ7;->mFrom:F

    const/4 v1, 0x2

    new-array v2, v1, [F

    const/4 v3, 0x0

    aput v0, v2, v3

    const/4 v0, 0x1

    const/high16 v4, 0x3f800000    # 1.0f

    aput v4, v2, v0

    const-string v5, "nr7"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {p1, v5, v2}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    move-result-object v2

    iget v5, p0, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/gh9bl8/cymLJ7;->mFrom:F

    new-array v6, v1, [F

    aput v5, v6, v3

    aput v4, v6, v0

    const-string v4, "nr8"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {p1, v4, v6}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    move-result-object p1

    new-array v1, v1, [Landroid/animation/ObjectAnimator;

    aput-object v2, v1, v3

    aput-object p1, v1, v0

    return-object v1
.end method
