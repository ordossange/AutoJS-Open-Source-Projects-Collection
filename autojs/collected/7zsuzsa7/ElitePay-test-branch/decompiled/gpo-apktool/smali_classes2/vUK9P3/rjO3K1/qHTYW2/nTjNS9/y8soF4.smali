.class public final LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;
.super Ljava/lang/Object;


# static fields
.field public static final AZTEC_DATA_10:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

.field public static final AZTEC_DATA_12:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

.field public static final AZTEC_DATA_6:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

.field public static final AZTEC_DATA_8:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

.field public static final AZTEC_PARAM:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

.field public static final DATA_MATRIX_FIELD_256:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

.field public static final MAXICODE_FIELD_64:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

.field public static final QR_CODE_FIELD_256:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;


# instance fields
.field private final expTable:[I

.field private final generatorBase:I

.field private final logTable:[I

.field private final one:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

.field private final primitive:I

.field private final size:I

.field private final zero:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    const/16 v1, 0x1069

    const/16 v2, 0x1000

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;-><init>(III)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->AZTEC_DATA_12:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    const/16 v1, 0x409

    const/16 v2, 0x400

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;-><init>(III)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->AZTEC_DATA_10:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    const/16 v1, 0x43

    const/16 v2, 0x40

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;-><init>(III)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->AZTEC_DATA_6:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    new-instance v1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    const/16 v2, 0x13

    const/16 v4, 0x10

    invoke-direct {v1, v2, v4, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;-><init>(III)V

    sput-object v1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->AZTEC_PARAM:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    new-instance v1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    const/4 v2, 0x0

    const/16 v4, 0x11d

    const/16 v5, 0x100

    invoke-direct {v1, v4, v5, v2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;-><init>(III)V

    sput-object v1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->QR_CODE_FIELD_256:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    new-instance v1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    const/16 v2, 0x12d

    invoke-direct {v1, v2, v5, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;-><init>(III)V

    sput-object v1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->DATA_MATRIX_FIELD_256:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    sput-object v1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->AZTEC_DATA_8:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->MAXICODE_FIELD_64:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    return-void
.end method

.method public constructor <init>(III)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->primitive:I

    iput p2, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->size:I

    iput p3, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->generatorBase:I

    new-array p3, p2, [I

    iput-object p3, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->expTable:[I

    new-array p3, p2, [I

    iput-object p3, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->logTable:[I

    const/4 p3, 0x1

    const/4 v0, 0x0

    move v2, p3

    move v1, v0

    :goto_1
    if-lt v1, p2, :cond_2

    :goto_2
    add-int/lit8 p1, p2, -0x1

    if-lt v0, p1, :cond_1

    new-instance p1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    new-array p2, p3, [I

    invoke-direct {p1, p0, p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;[I)V

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->zero:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    new-instance p1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    filled-new-array {p3}, [I

    move-result-object p2

    invoke-direct {p1, p0, p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;[I)V

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->one:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    return-void

    :cond_1
    iget-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->logTable:[I

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->expTable:[I

    aget v1, v1, v0

    aput v0, p1, v1

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_2
    iget-object v3, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->expTable:[I

    aput v2, v3, v1

    mul-int/lit8 v2, v2, 0x2

    if-lt v2, p2, :cond_3

    xor-int/2addr v2, p1

    add-int/lit8 v3, p2, -0x1

    and-int/2addr v2, v3

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1
.end method

.method static addOrSubtract(II)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    xor-int/2addr p0, p1

    return p0
.end method


# virtual methods
.method buildMonomial(II)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p1, :cond_2

    if-nez p2, :cond_1

    iget-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->zero:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    return-object p1

    :cond_1
    add-int/lit8 p1, p1, 0x1

    new-array p1, p1, [I

    const/4 v0, 0x0

    aput p2, p1, v0

    new-instance p2, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    invoke-direct {p2, p0, p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;[I)V

    return-object p2

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method exp(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->expTable:[I

    aget p1, v0, p1

    return p1
.end method

.method public getGeneratorBase()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->generatorBase:I

    return v0
.end method

.method getOne()LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->one:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    return-object v0
.end method

.method public getSize()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->size:I

    return v0
.end method

.method getZero()LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->zero:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    return-object v0
.end method

.method inverse(I)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->expTable:[I

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->size:I

    iget-object v2, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->logTable:[I

    aget p1, v2, p1

    sub-int/2addr v1, p1

    add-int/lit8 v1, v1, -0x1

    aget p1, v0, v1

    return p1

    :cond_1
    new-instance p1, Ljava/lang/ArithmeticException;

    invoke-direct {p1}, Ljava/lang/ArithmeticException;-><init>()V

    throw p1
.end method

.method log(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->logTable:[I

    aget p1, v0, p1

    return p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method multiply(II)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_2

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->expTable:[I

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->logTable:[I

    aget p1, v1, p1

    aget p2, v1, p2

    add-int/2addr p1, p2

    iget p2, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->size:I

    add-int/lit8 p2, p2, -0x1

    rem-int/2addr p1, p2

    aget p1, v0, p1

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "nNx"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->primitive:I

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const/16 v1, 0x2c

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->size:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
