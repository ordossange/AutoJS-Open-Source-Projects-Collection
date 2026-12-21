.class public LvUK9P3/x7n5I1/bWqvP0/nUVKb9/pz3ZI7;
.super Ljava/lang/RuntimeException;


# instance fields
.field private code:I

.field private msg:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    iput p1, p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/pz3ZI7;->code:I

    iput-object p2, p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/pz3ZI7;->msg:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getCode()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/pz3ZI7;->code:I

    return v0
.end method

.method public getMsg()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/pz3ZI7;->msg:Ljava/lang/String;

    return-object v0
.end method
