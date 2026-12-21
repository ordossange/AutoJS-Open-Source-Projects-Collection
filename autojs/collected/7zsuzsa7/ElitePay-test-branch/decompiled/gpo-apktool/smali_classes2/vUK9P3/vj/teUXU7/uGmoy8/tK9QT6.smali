.class public LvUK9P3/vj/teUXU7/uGmoy8/tK9QT6;
.super Ljava/lang/Object;


# instance fields
.field private isCheck:Z

.field private name:Ljava/lang/String;

.field private phone:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/tK9QT6;->name:Ljava/lang/String;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/uGmoy8/tK9QT6;->phone:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/tK9QT6;->name:Ljava/lang/String;

    return-object v0
.end method

.method public getPhone()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/tK9QT6;->phone:Ljava/lang/String;

    return-object v0
.end method

.method public isCheck()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/tK9QT6;->isCheck:Z

    return v0
.end method

.method public setCheck(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/tK9QT6;->isCheck:Z

    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/tK9QT6;->name:Ljava/lang/String;

    return-void
.end method

.method public setPhone(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/tK9QT6;->phone:Ljava/lang/String;

    return-void
.end method
