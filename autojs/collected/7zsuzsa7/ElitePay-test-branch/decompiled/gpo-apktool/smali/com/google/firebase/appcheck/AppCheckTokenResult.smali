.class public abstract Lcom/google/firebase/appcheck/AppCheckTokenResult;
.super Ljava/lang/Object;
.source "AppCheckTokenResult.java"


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 27
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract getError()Lcom/google/firebase/FirebaseException;
.end method

.method public abstract getToken()Ljava/lang/String;
.end method
