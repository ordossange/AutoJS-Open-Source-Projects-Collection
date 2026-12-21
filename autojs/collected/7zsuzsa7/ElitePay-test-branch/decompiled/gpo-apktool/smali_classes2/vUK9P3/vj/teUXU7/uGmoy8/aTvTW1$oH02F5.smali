.class public LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "oH02F5"
.end annotation


# instance fields
.field private declinedReasons:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private hasRenewalApplication:Z

.field private hasResubmitApplication:Z

.field private renewalApplicationStatus:Ljava/lang/String;

.field private resubmitApplicationStatus:Ljava/lang/String;

.field final synthetic this$0:LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1;


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->this$0:LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getDeclinedReasons()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->declinedReasons:Ljava/util/List;

    return-object v0
.end method

.method public getHasRenewalApplication()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->hasRenewalApplication:Z

    return v0
.end method

.method public getHasResubmitApplication()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->hasResubmitApplication:Z

    return v0
.end method

.method public getRenewalApplicationStatus()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->renewalApplicationStatus:Ljava/lang/String;

    return-object v0
.end method

.method public getResubmitApplicationStatus()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->resubmitApplicationStatus:Ljava/lang/String;

    return-object v0
.end method

.method public setDeclinedReasons(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->declinedReasons:Ljava/util/List;

    :cond_1
    return-void
.end method

.method public setHasRenewalApplication(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->hasRenewalApplication:Z

    return-void
.end method

.method public setHasResubmitApplication(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->hasResubmitApplication:Z

    return-void
.end method

.method public setRenewalApplicationStatus(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->renewalApplicationStatus:Ljava/lang/String;

    return-void
.end method

.method public setResubmitApplicationStatus(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->resubmitApplicationStatus:Ljava/lang/String;

    return-void
.end method
