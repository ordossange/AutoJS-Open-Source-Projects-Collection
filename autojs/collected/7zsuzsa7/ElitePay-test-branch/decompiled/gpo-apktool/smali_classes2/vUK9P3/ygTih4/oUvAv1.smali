.class public LvUK9P3/ygTih4/oUvAv1;
.super Landroid/widget/ImageView;


# instance fields
.field private mBitmap:Landroid/graphics/Bitmap;

.field private mInSampleSize:I

.field private mJpeg:LvUK9P3/ygTih4/w0Wq83;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/ygTih4/oUvAv1;->mInSampleSize:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/ygTih4/oUvAv1;->mInSampleSize:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/ygTih4/oUvAv1;->mInSampleSize:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/ygTih4/oUvAv1;->mInSampleSize:I

    return-void
.end method

.method private rhh1Q7(II)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lez p1, :cond_4

    if-lez p2, :cond_4

    iget-object v0, p0, LvUK9P3/ygTih4/oUvAv1;->mJpeg:LvUK9P3/ygTih4/w0Wq83;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, LvUK9P3/ygTih4/w0Wq83;->getWidth()I

    move-result v0

    iget-object v1, p0, LvUK9P3/ygTih4/oUvAv1;->mJpeg:LvUK9P3/ygTih4/w0Wq83;

    invoke-virtual {v1}, LvUK9P3/ygTih4/w0Wq83;->getHeight()I

    move-result v1

    mul-int v2, v0, v1

    int-to-float v2, v2

    mul-int v3, p1, p2

    int-to-float v3, v3

    const/high16 v4, 0x3fc00000    # 1.5f

    mul-float/2addr v3, v4

    cmpl-float v2, v2, v3

    const/4 v3, 0x0

    if-lez v2, :cond_3

    int-to-float p1, p1

    int-to-float v0, v0

    div-float/2addr p1, v0

    int-to-float p2, p2

    int-to-float v0, v1

    div-float/2addr p2, v0

    new-instance v0, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    cmpg-float v1, p1, p2

    const/high16 v2, 0x3f800000    # 1.0f

    if-gtz v1, :cond_1

    div-float/2addr v2, p1

    float-to-int p1, v2

    iput p1, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    goto :goto_1

    :cond_1
    div-float/2addr v2, p2

    float-to-int p1, v2

    iput p1, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    :goto_1
    iget p1, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    iget p2, p0, LvUK9P3/ygTih4/oUvAv1;->mInSampleSize:I

    if-ne p1, p2, :cond_2

    iget-object p1, p0, LvUK9P3/ygTih4/oUvAv1;->mBitmap:Landroid/graphics/Bitmap;

    if-nez p1, :cond_4

    :cond_2
    iget p1, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    iput p1, p0, LvUK9P3/ygTih4/oUvAv1;->mInSampleSize:I

    iget-object p1, p0, LvUK9P3/ygTih4/oUvAv1;->mJpeg:LvUK9P3/ygTih4/w0Wq83;

    invoke-virtual {p1}, LvUK9P3/ygTih4/w0Wq83;->getJpegBytes()[B

    move-result-object p1

    array-length p2, p1

    invoke-static {p1, v3, p2, v0}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/ygTih4/oUvAv1;->mBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, LvUK9P3/ygTih4/oUvAv1;->setImageBitmap(Landroid/graphics/Bitmap;)V

    goto :goto_2

    :cond_3
    iget-object p1, p0, LvUK9P3/ygTih4/oUvAv1;->mBitmap:Landroid/graphics/Bitmap;

    if-nez p1, :cond_4

    iget-object p1, p0, LvUK9P3/ygTih4/oUvAv1;->mJpeg:LvUK9P3/ygTih4/w0Wq83;

    invoke-virtual {p1}, LvUK9P3/ygTih4/w0Wq83;->getJpegBytes()[B

    move-result-object p1

    array-length p2, p1

    invoke-static {p1, v3, p2}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/ygTih4/oUvAv1;->mBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, LvUK9P3/ygTih4/oUvAv1;->setImageBitmap(Landroid/graphics/Bitmap;)V

    :cond_4
    :goto_2
    return-void
.end method


# virtual methods
.method protected onSizeChanged(IIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ImageView;->onSizeChanged(IIII)V

    invoke-direct {p0, p1, p2}, LvUK9P3/ygTih4/oUvAv1;->rhh1Q7(II)V

    return-void
.end method

.method public setJpeg(LvUK9P3/ygTih4/w0Wq83;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/ygTih4/oUvAv1;->setImageBitmap(Landroid/graphics/Bitmap;)V

    iput-object p1, p0, LvUK9P3/ygTih4/oUvAv1;->mJpeg:LvUK9P3/ygTih4/w0Wq83;

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/ygTih4/oUvAv1;->mInSampleSize:I

    iput-object v0, p0, LvUK9P3/ygTih4/oUvAv1;->mBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p0}, LvUK9P3/ygTih4/oUvAv1;->getWidth()I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/ygTih4/oUvAv1;->getHeight()I

    move-result v0

    invoke-direct {p0, p1, v0}, LvUK9P3/ygTih4/oUvAv1;->rhh1Q7(II)V

    return-void
.end method
