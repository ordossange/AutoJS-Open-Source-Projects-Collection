.class public final Landroidx/appcompat/resources/Compatibility;
.super Ljava/lang/Object;
.source "Compatibility.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/appcompat/resources/Compatibility$Api15Impl;,
        Landroidx/appcompat/resources/Compatibility$Api18Impl;,
        Landroidx/appcompat/resources/Compatibility$Api21Impl;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 44
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
