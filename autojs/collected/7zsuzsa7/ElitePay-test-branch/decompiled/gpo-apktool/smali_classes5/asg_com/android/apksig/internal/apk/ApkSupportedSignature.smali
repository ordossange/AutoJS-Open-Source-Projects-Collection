.class public Lasg_com/android/apksig/internal/apk/ApkSupportedSignature;
.super Ljava/lang/Object;
.source "ApkSupportedSignature.java"


# instance fields
.field public final algorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public final signature:[B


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

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/ApkSupportedSignature;->algorithm:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 32
    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/ApkSupportedSignature;->signature:[B

    return-void
.end method
