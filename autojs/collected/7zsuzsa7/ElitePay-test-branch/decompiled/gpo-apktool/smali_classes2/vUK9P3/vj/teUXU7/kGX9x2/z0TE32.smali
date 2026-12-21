.class public LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;
.super Ljava/lang/Object;


# static fields
.field public static final ALIGN_CENTER:[B

.field public static final ALIGN_LEFT:[B

.field public static final ALIGN_RIGHT:[B

.field public static final BOLD:[B

.field public static final BOLD_CANCEL:[B

.field public static final DOUBLE_HEIGHT:[B

.field public static final DOUBLE_HEIGHT_WIDTH:[B

.field public static final DOUBLE_WIDTH:[B

.field private static final LEFT_LENGTH:I = 0x14

.field private static final LEFT_TEXT_MAX_LENGTH:I = 0x8

.field private static final LINE_BYTE_SIZE:I = 0x20

.field public static final LINE_SPACING_DEFAULT:[B

.field public static final MEAL_NAME_MAX_LENGTH:I = 0x8

.field public static final NORMAL:[B

.field public static final RESET:[B

.field private static final RIGHT_LENGTH:I = 0xc

.field private static outputStream:Ljava/io/OutputStream;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x2

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    sput-object v1, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->RESET:[B

    const/4 v1, 0x3

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    sput-object v2, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->ALIGN_LEFT:[B

    new-array v2, v1, [B

    fill-array-data v2, :array_2

    sput-object v2, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->ALIGN_CENTER:[B

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    sput-object v2, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->ALIGN_RIGHT:[B

    new-array v2, v1, [B

    fill-array-data v2, :array_4

    sput-object v2, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->BOLD:[B

    new-array v2, v1, [B

    fill-array-data v2, :array_5

    sput-object v2, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->BOLD_CANCEL:[B

    new-array v2, v1, [B

    fill-array-data v2, :array_6

    sput-object v2, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->DOUBLE_HEIGHT_WIDTH:[B

    new-array v2, v1, [B

    fill-array-data v2, :array_7

    sput-object v2, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->DOUBLE_WIDTH:[B

    new-array v2, v1, [B

    fill-array-data v2, :array_8

    sput-object v2, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->DOUBLE_HEIGHT:[B

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    sput-object v1, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->NORMAL:[B

    new-array v0, v0, [B

    fill-array-data v0, :array_a

    sput-object v0, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->LINE_SPACING_DEFAULT:[B

    return-void

    nop

    :array_0
    .array-data 1
        0x1bt
        0x40t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x1bt
        0x61t
        0x0t
    .end array-data

    :array_2
    .array-data 1
        0x1bt
        0x61t
        0x1t
    .end array-data

    :array_3
    .array-data 1
        0x1bt
        0x61t
        0x2t
    .end array-data

    :array_4
    .array-data 1
        0x1bt
        0x45t
        0x1t
    .end array-data

    :array_5
    .array-data 1
        0x1bt
        0x45t
        0x0t
    .end array-data

    :array_6
    .array-data 1
        0x1dt
        0x21t
        0x11t
    .end array-data

    :array_7
    .array-data 1
        0x1dt
        0x21t
        0x10t
    .end array-data

    :array_8
    .array-data 1
        0x1dt
        0x21t
        0x1t
    .end array-data

    :array_9
    .array-data 1
        0x1dt
        0x21t
        0x0t
    .end array-data

    :array_a
    .array-data 1
        0x1bt
        0x32t
    .end array-data
.end method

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

.method public static dPo5k0(Landroid/graphics/Bitmap;)[B
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v2, 0x64

    invoke-virtual {p0, v1, v2, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    return-object p0
.end method

.method public static eM8V95([B)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    sget-object v0, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->outputStream:Ljava/io/OutputStream;

    invoke-virtual {v0, p0}, Ljava/io/OutputStream;->write([B)V

    sget-object p0, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->outputStream:Ljava/io/OutputStream;

    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V

    :goto_1
    return-void
.end method

.method public static fkcZP8(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->t2iRH5(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v8

    mul-int v9, p0, v8

    new-array v10, v9, [I

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v2, 0x0

    move-object v1, v10

    move v3, p0

    move v6, p0

    move v7, v8

    invoke-virtual/range {v0 .. v7}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    new-array v0, v9, [I

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    if-ge v2, v8, :cond_2

    move v3, v1

    :goto_2
    if-ge v3, p0, :cond_1

    mul-int v4, p0, v2

    add-int/2addr v4, v3

    aget v5, v10, v4

    const/high16 v6, 0xff0000

    and-int/2addr v5, v6

    shr-int/lit8 v5, v5, 0x10

    aput v5, v0, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    move v2, v1

    :goto_3
    if-ge v2, v8, :cond_8

    move v3, v1

    :goto_4
    if-ge v3, p0, :cond_7

    mul-int v4, p0, v2

    add-int/2addr v4, v3

    aget v5, v0, v4

    const/16 v6, 0x80

    if-lt v5, v6, :cond_3

    const/4 v6, -0x1

    aput v6, v10, v4

    add-int/lit16 v5, v5, -0xff

    goto :goto_5

    :cond_3
    const/high16 v6, -0x1000000

    aput v6, v10, v4

    :goto_5
    add-int/lit8 v6, p0, -0x1

    if-ge v3, v6, :cond_4

    add-int/lit8 v7, v8, -0x1

    if-ge v2, v7, :cond_4

    add-int/lit8 v4, v4, 0x1

    aget v6, v0, v4

    mul-int/lit8 v7, v5, 0x3

    div-int/lit8 v7, v7, 0x8

    add-int/2addr v6, v7

    aput v6, v0, v4

    add-int/lit8 v4, v2, 0x1

    mul-int/2addr v4, p0

    add-int/2addr v4, v3

    aget v6, v0, v4

    add-int/2addr v6, v7

    aput v6, v0, v4

    add-int/lit8 v4, v4, 0x1

    aget v6, v0, v4

    div-int/lit8 v5, v5, 0x4

    add-int/2addr v6, v5

    aput v6, v0, v4

    goto :goto_6

    :cond_4
    if-ne v3, v6, :cond_5

    add-int/lit8 v7, v8, -0x1

    if-ge v2, v7, :cond_5

    add-int/lit8 v4, v2, 0x1

    mul-int/2addr v4, p0

    add-int/2addr v4, v3

    aget v6, v0, v4

    mul-int/lit8 v5, v5, 0x3

    div-int/lit8 v5, v5, 0x8

    add-int/2addr v6, v5

    aput v6, v0, v4

    goto :goto_6

    :cond_5
    if-ge v3, v6, :cond_6

    add-int/lit8 v6, v8, -0x1

    if-ne v2, v6, :cond_6

    add-int/lit8 v4, v4, 0x1

    aget v6, v0, v4

    div-int/lit8 v5, v5, 0x4

    add-int/2addr v6, v5

    aput v6, v0, v4

    :cond_6
    :goto_6
    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_7
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_8
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p0, v8, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x0

    move-object v1, v0

    move-object v2, v10

    move v4, p0

    move v7, p0

    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    return-object v0
.end method

.method private static gJyhw6(III)I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-wide v0, 0x3fd322d0e5604189L    # 0.299

    int-to-double v2, p0

    mul-double/2addr v2, v0

    const-wide v0, 0x3fe2c8b439581062L    # 0.587

    int-to-double p0, p1

    mul-double/2addr p0, v0

    add-double/2addr v2, p0

    const-wide p0, 0x3fbd2f1a9fbe76c9L    # 0.114

    int-to-double v0, p2

    mul-double/2addr v0, p0

    add-double/2addr v2, v0

    double-to-int p0, v2

    return p0
.end method

.method public static gYyz42(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p0}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->wkjnm7(Ljava/lang/String;)I

    move-result v1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->wkjnm7(Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    rsub-int/lit8 p0, v1, 0x20

    sub-int/2addr p0, v2

    const/4 v1, 0x0

    :goto_1
    if-ge v1, p0, :cond_1

    const-string v2, "DD8t"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getOutputStream()Ljava/io/OutputStream;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->outputStream:Ljava/io/OutputStream;

    return-object v0
.end method

.method public static iynPq7(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    const/16 v3, 0x8

    if-le v1, v3, :cond_1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v1, "DD80"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :cond_1
    invoke-static {p0}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->wkjnm7(Ljava/lang/String;)I

    move-result v1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->wkjnm7(Ljava/lang/String;)I

    move-result v3

    invoke-static {p2}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->wkjnm7(Ljava/lang/String;)I

    move-result v4

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    rsub-int/lit8 p0, v1, 0x14

    div-int/lit8 v3, v3, 0x2

    sub-int/2addr p0, v3

    move v1, v2

    :goto_1
    const-string v5, "DD8L"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-ge v1, p0, :cond_2

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    rsub-int/lit8 p0, v3, 0xc

    sub-int/2addr p0, v4

    :goto_2
    if-ge v2, p0, :cond_3

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result p0

    add-int/lit8 p0, p0, -0x1

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result p1

    invoke-virtual {v0, p0, p1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static nnN7A3(Landroid/graphics/Bitmap;)[B
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    mul-int/2addr v0, v1

    const/16 v1, 0x8

    div-int/2addr v0, v1

    add-int/lit16 v0, v0, 0x1f40

    new-array v0, v0, [B

    const/4 v2, 0x0

    const/16 v3, 0x1b

    aput-byte v3, v0, v2

    const/16 v4, 0x33

    const/4 v5, 0x1

    aput-byte v4, v0, v5

    const/4 v4, 0x2

    aput-byte v2, v0, v4

    const/4 v4, 0x3

    move v5, v2

    move v6, v4

    :goto_1
    int-to-float v7, v5

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v8

    int-to-float v8, v8

    const/high16 v9, 0x41c00000    # 24.0f

    div-float/2addr v8, v9

    cmpg-float v7, v7, v8

    if-gez v7, :cond_4

    add-int/lit8 v7, v6, 0x1

    aput-byte v3, v0, v6

    add-int/lit8 v8, v6, 0x2

    const/16 v9, 0x2a

    aput-byte v9, v0, v7

    add-int/lit8 v7, v6, 0x3

    const/16 v9, 0x21

    aput-byte v9, v0, v8

    add-int/lit8 v8, v6, 0x4

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v9

    rem-int/lit16 v9, v9, 0x100

    int-to-byte v9, v9

    aput-byte v9, v0, v7

    add-int/lit8 v6, v6, 0x5

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    div-int/lit16 v7, v7, 0x100

    int-to-byte v7, v7

    aput-byte v7, v0, v8

    move v7, v2

    :goto_2
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v8

    if-ge v7, v8, :cond_3

    move v8, v2

    :goto_3
    if-ge v8, v4, :cond_2

    move v9, v2

    :goto_4
    if-ge v9, v1, :cond_1

    mul-int/lit8 v10, v5, 0x18

    mul-int/lit8 v11, v8, 0x8

    add-int/2addr v10, v11

    add-int/2addr v10, v9

    invoke-static {v7, v10, p0}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->tDVbt7(IILandroid/graphics/Bitmap;)B

    move-result v10

    aget-byte v11, v0, v6

    add-int/2addr v10, v11

    add-int/2addr v11, v10

    int-to-byte v10, v11

    aput-byte v10, v0, v6

    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    :cond_1
    add-int/lit8 v6, v6, 0x1

    add-int/lit8 v8, v8, 0x1

    goto :goto_3

    :cond_2
    add-int/lit8 v7, v7, 0x1

    goto :goto_2

    :cond_3
    add-int/lit8 v7, v6, 0x1

    const/16 v8, 0xa

    aput-byte v8, v0, v6

    add-int/lit8 v5, v5, 0x1

    move v6, v7

    goto :goto_1

    :cond_4
    return-object v0
.end method

.method public static pbh6o0(Landroid/content/Context;Landroid/widget/LinearLayout;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/hkaN99;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->nAXRX6(Landroid/view/View;)Landroid/graphics/Bitmap;

    move-result-object p1

    const/4 v1, 0x0

    new-array v1, v1, [B

    :try_start_0
    invoke-static {p1}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->fkcZP8(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->nnN7A3(Landroid/graphics/Bitmap;)[B

    move-result-object v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :goto_1
    const-string p1, "DD8e"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public static rA1OB9(Ljava/io/OutputStream;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sput-object p0, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->outputStream:Ljava/io/OutputStream;

    return-void
.end method

.method public static rhhsI8(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    const-string v0, "gbk"

    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p0

    sget-object v0, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->outputStream:Ljava/io/OutputStream;

    array-length v1, p0

    const/4 v2, 0x0

    invoke-virtual {v0, p0, v2, v1}, Ljava/io/OutputStream;->write([BII)V

    sget-object p0, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->outputStream:Ljava/io/OutputStream;

    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V

    :goto_1
    return-void
.end method

.method public static t0Hn82(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-object p0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x8

    if-le v0, v1, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v2, 0x0

    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    const-string v0, "DD8m"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :cond_2
    return-object p0
.end method

.method public static t2iRH5(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/16 v3, 0x186

    const/16 v4, 0x2a8

    invoke-static {v3, v4, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v2

    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    const/4 v6, -0x1

    invoke-virtual {v5, v6}, Landroid/graphics/Canvas;->drawColor(I)V

    new-instance v6, Landroid/graphics/Rect;

    const/4 v7, 0x0

    invoke-direct {v6, v7, v7, v0, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0, v7, v7, v3, v4}, Landroid/graphics/Rect;-><init>(IIII)V

    const/4 v1, 0x0

    invoke-virtual {v5, p0, v6, v0, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    return-object v2
.end method

.method public static tDVbt7(IILandroid/graphics/Bitmap;)B
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    const/4 v1, 0x0

    if-ge p0, v0, :cond_1

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    if-ge p1, v0, :cond_1

    invoke-virtual {p2, p0, p1}, Landroid/graphics/Bitmap;->getPixel(II)I

    move-result p0

    const/high16 p1, 0xff0000

    and-int/2addr p1, p0

    shr-int/lit8 p1, p1, 0x10

    const p2, 0xff00

    and-int/2addr p2, p0

    shr-int/lit8 p2, p2, 0x8

    and-int/lit16 p0, p0, 0xff

    invoke-static {p1, p2, p0}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->gJyhw6(III)I

    move-result p0

    const/16 p1, 0x80

    if-ge p0, p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method private static wkjnm7(Ljava/lang/String;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DD8I"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p0

    array-length p0, p0

    return p0
.end method
