.class public LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;
.super Ljava/lang/Thread;


# instance fields
.field private callback:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;

.field private imgPath:Ljava/lang/String;

.field private scanBitmap:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(Ljava/lang/String;LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->imgPath:Ljava/lang/String;

    iput-object p2, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->callback:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Ljava/lang/Thread;->run()V

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->imgPath:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->callback:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;

    if-nez v0, :cond_1

    goto/16 :goto_3

    :cond_1
    new-instance v0, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    const/4 v1, 0x1

    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    iget-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->imgPath:Ljava/lang/String;

    invoke-static {v2, v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v2

    iput-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->scanBitmap:Landroid/graphics/Bitmap;

    const/4 v2, 0x0

    iput-boolean v2, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    iget v2, v0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    int-to-float v2, v2

    const/high16 v3, 0x43c80000    # 400.0f

    div-float/2addr v2, v3

    float-to-int v2, v2

    if-gtz v2, :cond_2

    goto :goto_1

    :cond_2
    move v1, v2

    :goto_1
    iput v1, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->imgPath:Ljava/lang/String;

    invoke-static {v1, v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->scanBitmap:Landroid/graphics/Bitmap;

    new-instance v0, Lcom/google/zxing/MultiFormatReader;

    invoke-direct {v0}, Lcom/google/zxing/MultiFormatReader;-><init>()V

    new-instance v1, Ljava/util/Hashtable;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Ljava/util/Hashtable;-><init>(I)V

    new-instance v2, Ljava/util/Vector;

    invoke-direct {v2}, Ljava/util/Vector;-><init>()V

    invoke-virtual {v2}, Ljava/util/Vector;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_3

    new-instance v2, Ljava/util/Vector;

    invoke-direct {v2}, Ljava/util/Vector;-><init>()V

    sget-object v3, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/stvGY4;->ONE_D_FORMATS:Ljava/util/Set;

    invoke-virtual {v2, v3}, Ljava/util/Vector;->addAll(Ljava/util/Collection;)Z

    sget-object v3, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/stvGY4;->QR_CODE_FORMATS:Ljava/util/Set;

    invoke-virtual {v2, v3}, Ljava/util/Vector;->addAll(Ljava/util/Collection;)Z

    sget-object v3, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/stvGY4;->DATA_MATRIX_FORMATS:Ljava/util/Set;

    invoke-virtual {v2, v3}, Ljava/util/Vector;->addAll(Ljava/util/Collection;)Z

    :cond_3
    sget-object v3, Lcom/google/zxing/DecodeHintType;->POSSIBLE_FORMATS:Lcom/google/zxing/DecodeHintType;

    invoke-virtual {v1, v3, v2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v2, Lcom/google/zxing/DecodeHintType;->CHARACTER_SET:Lcom/google/zxing/DecodeHintType;

    const-string v3, "DDET"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lcom/google/zxing/MultiFormatReader;->setHints(Ljava/util/Map;)V

    :try_start_0
    new-instance v1, Lcom/google/zxing/BinaryBitmap;

    new-instance v2, Lcom/google/zxing/common/HybridBinarizer;

    new-instance v3, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;

    iget-object v4, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->scanBitmap:Landroid/graphics/Bitmap;

    invoke-direct {v3, v4}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/hfbTq5;-><init>(Landroid/graphics/Bitmap;)V

    invoke-direct {v2, v3}, Lcom/google/zxing/common/HybridBinarizer;-><init>(Lcom/google/zxing/LuminanceSource;)V

    invoke-direct {v1, v2}, Lcom/google/zxing/BinaryBitmap;-><init>(Lcom/google/zxing/Binarizer;)V

    invoke-virtual {v0, v1}, Lcom/google/zxing/MultiFormatReader;->decodeWithState(Lcom/google/zxing/BinaryBitmap;)Lcom/google/zxing/Result;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_4

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->callback:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;

    invoke-interface {v1, v0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;->onImageDecodeSuccess(Lcom/google/zxing/Result;)V

    goto :goto_3

    :cond_4
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/v0Ggm4;->callback:LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;

    invoke-interface {v0}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ntZa21;->onImageDecodeFailed()V

    :cond_5
    :goto_3
    return-void
.end method
