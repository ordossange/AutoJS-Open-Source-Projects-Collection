.class public LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;
.super Ljava/lang/Exception;


# instance fields
.field private code:I

.field private displayMessage:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    iput p2, p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;->code:I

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
    iget v0, p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;->code:I

    return v0
.end method

.method public getDisplayMessage()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;->displayMessage:Ljava/lang/String;

    return-object v0
.end method

.method public setDisplayMessage(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/nUVKb9/bv8iA8;->displayMessage:Ljava/lang/String;

    return-void
.end method
