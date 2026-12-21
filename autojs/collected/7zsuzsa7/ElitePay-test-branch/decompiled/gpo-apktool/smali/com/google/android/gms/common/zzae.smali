.class public final Lcom/google/android/gms/common/zzae;
.super Ljava/lang/IllegalStateException;
.source "com.google.android.gms:play-services-basement@@18.1.0"


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 1
    :goto_0
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    return-void
.end method
