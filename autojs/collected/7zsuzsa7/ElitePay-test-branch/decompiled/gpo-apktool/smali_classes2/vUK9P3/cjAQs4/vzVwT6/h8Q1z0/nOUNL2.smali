.class public final LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;
.super Ljava/lang/Thread;


# instance fields
.field private final activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

.field private final decodeFormats:Ljava/util/Vector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Vector<",
            "Lcom/google/zxing/BarcodeFormat;",
            ">;"
        }
    .end annotation
.end field

.field private handler:Landroid/os/Handler;

.field private final handlerInitLatch:Ljava/util/concurrent/CountDownLatch;

.field private final hints:Ljava/util/Hashtable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Hashtable<",
            "Lcom/google/zxing/DecodeHintType;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;Lcom/google/zxing/ResultPointCallback;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->handlerInitLatch:Ljava/util/concurrent/CountDownLatch;

    new-instance p1, Ljava/util/Hashtable;

    invoke-direct {p1}, Ljava/util/Hashtable;-><init>()V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->hints:Ljava/util/Hashtable;

    new-instance v0, Ljava/util/Vector;

    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->decodeFormats:Ljava/util/Vector;

    sget-object v1, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/stvGY4;->ONE_D_FORMATS:Ljava/util/Set;

    invoke-virtual {v0, v1}, Ljava/util/Vector;->addAll(Ljava/util/Collection;)Z

    sget-object v1, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/stvGY4;->QR_CODE_FORMATS:Ljava/util/Set;

    invoke-virtual {v0, v1}, Ljava/util/Vector;->addAll(Ljava/util/Collection;)Z

    sget-object v1, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/stvGY4;->DATA_MATRIX_FORMATS:Ljava/util/Set;

    invoke-virtual {v0, v1}, Ljava/util/Vector;->addAll(Ljava/util/Collection;)Z

    sget-object v1, Lcom/google/zxing/DecodeHintType;->POSSIBLE_FORMATS:Lcom/google/zxing/DecodeHintType;

    invoke-virtual {p1, v1, v0}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lcom/google/zxing/DecodeHintType;->CHARACTER_SET:Lcom/google/zxing/DecodeHintType;

    const-string v1, "DDEW"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lcom/google/zxing/DecodeHintType;->NEED_RESULT_POINT_CALLBACK:Lcom/google/zxing/DecodeHintType;

    invoke-virtual {p1, v0, p2}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public getHandler()Landroid/os/Handler;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->handlerInitLatch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->handler:Landroid/os/Handler;

    return-object v0
.end method

.method public run()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroid/os/Looper;->prepare()V

    new-instance v0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->activity:LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;

    iget-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->hints:Ljava/util/Hashtable;

    invoke-direct {v0, v1, v2}, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/ilCo95;-><init>(LvUK9P3/cjAQs4/vzVwT6/wIPNN9/cYIow0;Ljava/util/Map;)V

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->handler:Landroid/os/Handler;

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/h8Q1z0/nOUNL2;->handlerInitLatch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    invoke-static {}, Landroid/os/Looper;->loop()V

    return-void
.end method
