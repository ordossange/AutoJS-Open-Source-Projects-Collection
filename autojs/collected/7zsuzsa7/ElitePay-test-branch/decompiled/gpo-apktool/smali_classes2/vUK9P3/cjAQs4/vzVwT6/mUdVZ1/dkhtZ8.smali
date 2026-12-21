.class public final LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/dkhtZ8;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/google/zxing/ResultPointCallback;


# instance fields
.field private final viewfinderView:LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;


# direct methods
.method public constructor <init>(LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/dkhtZ8;->viewfinderView:LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;

    return-void
.end method


# virtual methods
.method public foundPossibleResultPoint(Lcom/google/zxing/ResultPoint;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/dkhtZ8;->viewfinderView:LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;

    invoke-virtual {v0, p1}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->addPossibleResultPoint(Lcom/google/zxing/ResultPoint;)V

    return-void
.end method
