.class public LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;
.super Ljava/lang/Object;


# instance fields
.field private privatekey:[B

.field private publickey:[B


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
.method public getPrivatekey()[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;->privatekey:[B

    return-object v0
.end method

.method public getPublickey()[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;->publickey:[B

    return-object v0
.end method

.method public setPrivatekey([B)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;->privatekey:[B

    return-void
.end method

.method public setPublickey([B)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/pPOqQ6;->publickey:[B

    return-void
.end method
