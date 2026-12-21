.class final LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;
.super Ljava/lang/Object;


# instance fields
.field private final dataBytes:[B

.field private final errorCorrectionBytes:[B


# direct methods
.method constructor <init>([B[B)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;->dataBytes:[B

    iput-object p2, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;->errorCorrectionBytes:[B

    return-void
.end method


# virtual methods
.method public getDataBytes()[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;->dataBytes:[B

    return-object v0
.end method

.method public getErrorCorrectionBytes()[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;->errorCorrectionBytes:[B

    return-object v0
.end method
