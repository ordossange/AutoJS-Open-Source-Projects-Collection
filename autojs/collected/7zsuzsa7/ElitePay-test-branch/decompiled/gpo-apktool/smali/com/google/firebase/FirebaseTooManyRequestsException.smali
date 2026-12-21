.class public Lcom/google/firebase/FirebaseTooManyRequestsException;
.super Lcom/google/firebase/FirebaseException;
.source "FirebaseTooManyRequestsException.java"


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 26
    :goto_0
    invoke-direct {p0, p1}, Lcom/google/firebase/FirebaseException;-><init>(Ljava/lang/String;)V

    return-void
.end method
