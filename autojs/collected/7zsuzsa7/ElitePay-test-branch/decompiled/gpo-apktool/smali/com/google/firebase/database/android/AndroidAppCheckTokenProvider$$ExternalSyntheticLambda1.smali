.class public final synthetic Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Lcom/google/firebase/inject/Deferred$DeferredHandler;


# instance fields
.field public final synthetic f$0:Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 0
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider$$ExternalSyntheticLambda1;->f$0:Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider;

    return-void
.end method


# virtual methods
.method public final handle(Lcom/google/firebase/inject/Provider;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 0
    :goto_0
    iget-object v0, p0, Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider$$ExternalSyntheticLambda1;->f$0:Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider;

    invoke-virtual {v0, p1}, Lcom/google/firebase/database/android/AndroidAppCheckTokenProvider;->lambda$new$0$com-google-firebase-database-android-AndroidAppCheckTokenProvider(Lcom/google/firebase/inject/Provider;)V

    return-void
.end method
