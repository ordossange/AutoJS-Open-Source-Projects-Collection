.class Lcom/google/firebase/database/connection/Constants;
.super Ljava/lang/Object;
.source "Constants.java"


# static fields
.field public static final DOT_INFO_SERVERTIME_OFFSET:Ljava/lang/String; = "serverTimeOffset"

.field public static final WIRE_PROTOCOL_VERSION:Ljava/lang/String; = "5"


# direct methods
.method constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 17
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
