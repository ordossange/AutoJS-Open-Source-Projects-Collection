.class public Lme/acTbh1/pJPvL9/scX568;
.super Ljava/lang/Object;

# interfaces
.implements Lme/acTbh1/pJPvL9/p4I1X0;


# instance fields
.field private final mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;


# direct methods
.method public constructor <init>(Lme/acTbh1/pJPvL9/p4I1X0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lme/acTbh1/pJPvL9/scX568;->mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

    return-void
.end method


# virtual methods
.method public applyAdapt(Ljava/lang/Object;Landroid/app/Activity;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getOnAdaptListener()Lme/acTbh1/pJPvL9/ehxvL8;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, Lme/acTbh1/pJPvL9/ehxvL8;->onAdaptBefore(Ljava/lang/Object;Landroid/app/Activity;)V

    :cond_1
    iget-object v1, p0, Lme/acTbh1/pJPvL9/scX568;->mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

    if-eqz v1, :cond_2

    invoke-interface {v1, p1, p2}, Lme/acTbh1/pJPvL9/p4I1X0;->applyAdapt(Ljava/lang/Object;Landroid/app/Activity;)V

    :cond_2
    if-eqz v0, :cond_3

    invoke-interface {v0, p1, p2}, Lme/acTbh1/pJPvL9/ehxvL8;->onAdaptAfter(Ljava/lang/Object;Landroid/app/Activity;)V

    :cond_3
    return-void
.end method
