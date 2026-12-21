.class public Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$NoSupportedSignaturesException;
.super Lasg_com/android/apksig/internal/apk/NoApkSupportedSignaturesException;
.source "ApkSigningBlockUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "NoSupportedSignaturesException"
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "message"
        }
    .end annotation

    .line 1117
    invoke-direct {p0, p1}, Lasg_com/android/apksig/internal/apk/NoApkSupportedSignaturesException;-><init>(Ljava/lang/String;)V

    return-void
.end method
