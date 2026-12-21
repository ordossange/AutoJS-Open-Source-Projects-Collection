.class public LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;
.super Lcom/google/zxing/LuminanceSource;


# instance fields
.field private bitmapPixels:[B


# direct methods
.method public constructor <init>(Landroid/graphics/Bitmap;)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    invoke-direct {p0, v0, v1}, Lcom/google/zxing/LuminanceSource;-><init>(II)V

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    mul-int/2addr v0, v1

    new-array v9, v0, [I

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    mul-int/2addr v1, v2

    new-array v1, v1, [B

    iput-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;->bitmapPixels:[B

    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;->getWidth()I

    move-result v4

    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;->getWidth()I

    move-result v7

    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;->getHeight()I

    move-result v8

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, p1

    move-object v2, v9

    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    const/4 p1, 0x0

    :goto_1
    if-ge p1, v0, :cond_1

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;->bitmapPixels:[B

    aget v2, v9, p1

    int-to-byte v2, v2

    aput-byte v2, v1, p1

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method


# virtual methods
.method public getMatrix()[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;->bitmapPixels:[B

    return-object v0
.end method

.method public getRow(I[B)[B
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;->bitmapPixels:[B

    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;->getWidth()I

    move-result v1

    mul-int/2addr p1, v1

    const/4 v1, 0x0

    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;->getWidth()I

    move-result v2

    invoke-static {v0, p1, p2, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object p2
.end method
