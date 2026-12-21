.class public LvUK9P3/vj/teUXU7/uGmoy8/guE4m2$oH02F5;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/vj/teUXU7/uGmoy8/guE4m2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "oH02F5"
.end annotation


# instance fields
.field private message:Ljava/lang/String;

.field private processed:Z

.field final synthetic this$0:LvUK9P3/vj/teUXU7/uGmoy8/guE4m2;


# direct methods
.method public constructor <init>(LvUK9P3/vj/teUXU7/uGmoy8/guE4m2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/guE4m2$oH02F5;->this$0:LvUK9P3/vj/teUXU7/uGmoy8/guE4m2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getMessage()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/guE4m2$oH02F5;->message:Ljava/lang/String;

    return-object v0
.end method

.method public getProcessed()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/uGmoy8/guE4m2$oH02F5;->processed:Z

    return v0
.end method

.method public setMessage(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/guE4m2$oH02F5;->message:Ljava/lang/String;

    return-void
.end method

.method public setProcessed(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/uGmoy8/guE4m2$oH02F5;->processed:Z

    return-void
.end method
