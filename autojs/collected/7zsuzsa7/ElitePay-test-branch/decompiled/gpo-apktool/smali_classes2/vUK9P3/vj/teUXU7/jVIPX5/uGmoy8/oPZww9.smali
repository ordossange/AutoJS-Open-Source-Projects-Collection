.class public LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;
.super Ljava/lang/Object;


# instance fields
.field private finger:Z

.field private id:Ljava/lang/Long;

.field private phone:Ljava/lang/String;

.field private pin:Ljava/lang/String;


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

.method public constructor <init>(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->id:Ljava/lang/Long;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->phone:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->pin:Ljava/lang/String;

    iput-boolean p4, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->finger:Z

    return-void
.end method


# virtual methods
.method public getFinger()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->finger:Z

    return v0
.end method

.method public getId()Ljava/lang/Long;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->id:Ljava/lang/Long;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->phone:Ljava/lang/String;

    return-object v0
.end method

.method public getPin()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->pin:Ljava/lang/String;

    return-object v0
.end method

.method public setFinger(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->finger:Z

    return-void
.end method

.method public setId(Ljava/lang/Long;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->id:Ljava/lang/Long;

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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->phone:Ljava/lang/String;

    return-void
.end method

.method public setPin(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/oPZww9;->pin:Ljava/lang/String;

    return-void
.end method
