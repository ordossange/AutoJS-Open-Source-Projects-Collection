.class public final Landroidx/core/content/UnusedAppRestrictionsConstants;
.super Ljava/lang/Object;
.source "UnusedAppRestrictionsConstants.java"


# static fields
.field public static final API_30:I = 0x4

.field public static final API_30_BACKPORT:I = 0x3

.field public static final API_31:I = 0x5

.field public static final DISABLED:I = 0x2

.field public static final ERROR:I = 0x0

.field public static final FEATURE_NOT_AVAILABLE:I = 0x1


# direct methods
.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 24
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
