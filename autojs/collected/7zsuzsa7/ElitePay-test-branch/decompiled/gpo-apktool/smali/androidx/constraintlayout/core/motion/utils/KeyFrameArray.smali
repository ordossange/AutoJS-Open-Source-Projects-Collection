.class public Landroidx/constraintlayout/core/motion/utils/KeyFrameArray;
.super Ljava/lang/Object;
.source "KeyFrameArray.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$FloatArray;,
        Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$CustomVar;,
        Landroidx/constraintlayout/core/motion/utils/KeyFrameArray$CustomArray;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 23
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
