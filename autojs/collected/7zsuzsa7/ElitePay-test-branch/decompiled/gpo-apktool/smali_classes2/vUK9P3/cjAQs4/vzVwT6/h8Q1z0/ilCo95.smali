.class public final LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;
.super Landroid/os/Handler;


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

.field private final multiFormatReader:Lcom/google/zxing/MultiFormatReader;

.field private running:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v1, 0x0

    const-string v0, "DDEn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->TAG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method constructor <init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;",
            "Ljava/util/Map<",
            "Lcom/google/zxing/DecodeHintType;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->running:Z

    new-instance v0, Lcom/google/zxing/MultiFormatReader;

    invoke-direct {v0}, Lcom/google/zxing/MultiFormatReader;-><init>()V

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->multiFormatReader:Lcom/google/zxing/MultiFormatReader;

    invoke-virtual {v0, p2}, Lcom/google/zxing/MultiFormatReader;->setHints(Ljava/util/Map;)V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    return-void
.end method

.method private decode([BII)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p1

    new-array v0, v0, [B

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    if-ge v2, p3, :cond_2

    move v3, v1

    :goto_2
    if-ge v3, p2, :cond_1

    mul-int v4, v3, p3

    add-int/2addr v4, p3

    sub-int/2addr v4, v2

    add-int/lit8 v4, v4, -0x1

    mul-int v5, v2, p2

    add-int/2addr v5, v3

    aget-byte v5, p1, v5

    aput-byte v5, v0, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-virtual {p1}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->getCameraManager()LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    move-result-object p1

    invoke-virtual {p1, v0, p3, p2}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->buildLuminanceSource([BII)Lcom/google/zxing/PlanarYUVLuminanceSource;

    move-result-object p1

    if-eqz p1, :cond_3

    new-instance p2, Lcom/google/zxing/BinaryBitmap;

    new-instance p3, Lcom/google/zxing/common/HybridBinarizer;

    invoke-direct {p3, p1}, Lcom/google/zxing/common/HybridBinarizer;-><init>(Lcom/google/zxing/LuminanceSource;)V

    invoke-direct {p2, p3}, Lcom/google/zxing/BinaryBitmap;-><init>(Lcom/google/zxing/Binarizer;)V

    :try_start_0
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->multiFormatReader:Lcom/google/zxing/MultiFormatReader;

    invoke-virtual {p1, p2}, Lcom/google/zxing/MultiFormatReader;->decodeWithState(Lcom/google/zxing/BinaryBitmap;)Lcom/google/zxing/Result;

    move-result-object p1
    :try_end_0
    .catch Lcom/google/zxing/ReaderException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p2, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->multiFormatReader:Lcom/google/zxing/MultiFormatReader;

    invoke-virtual {p2}, Lcom/google/zxing/MultiFormatReader;->reset()V

    goto :goto_3

    :catchall_0
    move-exception p1

    iget-object p2, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->multiFormatReader:Lcom/google/zxing/MultiFormatReader;

    invoke-virtual {p2}, Lcom/google/zxing/MultiFormatReader;->reset()V

    throw p1

    :catch_0
    iget-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->multiFormatReader:Lcom/google/zxing/MultiFormatReader;

    invoke-virtual {p1}, Lcom/google/zxing/MultiFormatReader;->reset()V

    :cond_3
    const/4 p1, 0x0

    :goto_3
    iget-object p2, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    invoke-virtual {p2}, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;->getHandler()Landroid/os/Handler;

    move-result-object p2

    if-eqz p1, :cond_4

    if-eqz p2, :cond_5

    const/4 p3, 0x3

    invoke-static {p2, p3, p1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    goto :goto_4

    :cond_4
    if-eqz p2, :cond_5

    const/4 p1, 0x2

    invoke-static {p2, p1}, Landroid/os/Message;->obtain(Landroid/os/Handler;I)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_5
    :goto_4
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->running:Z

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 p1, 0x5

    if-eq v0, p1, :cond_2

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->running:Z

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Looper;->quit()V

    goto :goto_1

    :cond_3
    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, [B

    iget v1, p1, Landroid/os/Message;->arg1:I

    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-direct {p0, v0, v1, p1}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;->decode([BII)V

    :goto_1
    return-void
.end method
