.class public interface abstract Lcom/journeyapps/barcodescanner/BarcodeCallback;
.super Ljava/lang/Object;
.source "BarcodeCallback.java"


# virtual methods
.method public abstract barcodeResult(Lcom/journeyapps/barcodescanner/BarcodeResult;)V
.end method

.method public possibleResultPoints(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/zxing/ResultPoint;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
