.class public Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;
.super Ljava/lang/Object;
.source "ApkSigningBlockUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SignerConfig"
.end annotation


# instance fields
.field public certificates:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/security/cert/X509Certificate;",
            ">;"
        }
    .end annotation
.end field

.field public keyConfig:Lasg_com/android/apksig/KeyConfig;

.field public maxSdkVersion:I

.field public minSdkVersion:I

.field public privateKey:Ljava/security/PrivateKey;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public signatureAlgorithms:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;",
            ">;"
        }
    .end annotation
.end field

.field public signerTargetsDevRelease:Z

.field public signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1256
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
