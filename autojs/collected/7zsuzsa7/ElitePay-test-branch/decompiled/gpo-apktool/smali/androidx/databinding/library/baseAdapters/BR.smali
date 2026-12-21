.class public Landroidx/databinding/library/baseAdapters/BR;
.super Ljava/lang/Object;
.source "BR.java"


# static fields
.field public static final _all:I = 0x0

.field public static final right:I = 0x1

.field public static final title:I = 0x2

.field public static final titleBarListener:I = 0x3


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
