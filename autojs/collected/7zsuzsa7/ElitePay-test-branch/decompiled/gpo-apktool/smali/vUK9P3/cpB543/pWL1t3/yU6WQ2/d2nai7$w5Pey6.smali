.class public LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "w5Pey6"
.end annotation


# instance fields
.field private value:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;


# direct methods
.method public constructor <init>()V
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
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;->value:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;

    invoke-interface {v0, p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;->onRightClick(Landroid/view/View;)V

    return-void
.end method

.method public setValue(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/d2nai7$w5Pey6;->value:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;

    if-nez p1, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    move-object p1, p0

    :goto_1
    return-object p1
.end method
