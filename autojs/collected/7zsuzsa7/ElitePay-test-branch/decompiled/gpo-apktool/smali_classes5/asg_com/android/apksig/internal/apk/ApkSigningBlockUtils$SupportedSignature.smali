.class public Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SupportedSignature;
.super Lasg_com/android/apksig/internal/apk/ApkSupportedSignature;
.source "ApkSigningBlockUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SupportedSignature"
.end annotation


# direct methods
.method public constructor <init>(Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;[B)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "algorithm",
            "signature"
        }
    .end annotation

    .line 1438
    invoke-direct {p0, p1, p2}, Lasg_com/android/apksig/internal/apk/ApkSupportedSignature;-><init>(Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;[B)V

    return-void
.end method
