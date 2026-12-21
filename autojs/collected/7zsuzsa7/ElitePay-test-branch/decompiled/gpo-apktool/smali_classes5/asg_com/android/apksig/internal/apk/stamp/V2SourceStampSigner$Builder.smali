.class public Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;
.super Ljava/lang/Object;
.source "V2SourceStampSigner.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field private final mSignatureSchemeDigestInfos:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;>;"
        }
    .end annotation
.end field

.field private final mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

.field private mSourceStampTimestampEnabled:Z


# direct methods
.method public constructor <init>(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "sourceStampSignerConfig",
            "signatureSchemeDigestInfos"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/Map<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "[B>;>;)V"
        }
    .end annotation

    .line 264
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 257
    iput-boolean v0, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->mSourceStampTimestampEnabled:Z

    .line 265
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    .line 266
    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->mSignatureSchemeDigestInfos:Ljava/util/Map;

    return-void
.end method

.method static synthetic access$000(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;)Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;
    .locals 0

    .line 254
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->mSourceStampSignerConfig:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$SignerConfig;

    return-object p0
.end method

.method static synthetic access$100(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;)Ljava/util/Map;
    .locals 0

    .line 254
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->mSignatureSchemeDigestInfos:Ljava/util/Map;

    return-object p0
.end method

.method static synthetic access$200(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;)Z
    .locals 0

    .line 254
    iget-boolean p0, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->mSourceStampTimestampEnabled:Z

    return p0
.end method


# virtual methods
.method public build()Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;
    .locals 2

    .line 283
    new-instance v0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner;-><init>(Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$1;)V

    return-object v0
.end method

.method public setSourceStampTimestampEnabled(Z)Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .line 274
    iput-boolean p1, p0, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampSigner$Builder;->mSourceStampTimestampEnabled:Z

    return-object p0
.end method
