.class public Lcom/google/android/gms/actions/SearchIntents;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-basement@@18.1.0"


# static fields
.field public static final ACTION_SEARCH:Ljava/lang/String; = "com.google.android.gms.actions.SEARCH_ACTION"

.field public static final EXTRA_QUERY:Ljava/lang/String; = "query"


# direct methods
.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
