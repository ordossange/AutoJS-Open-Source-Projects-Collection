.class public Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;
.super Ljava/lang/Object;
.source "V3SchemeVerifier.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field private mApk:Lasg_com/android/apksig/util/DataSource;

.field private mApkSignatureSchemeV3Block:Ljava/nio/ByteBuffer;

.field private mBlockId:I

.field private mContentDigestsToVerify:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            ">;"
        }
    .end annotation
.end field

.field private mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

.field private mFullVerification:Z

.field private mMaxSdkVersion:I

.field private mMinSdkVersion:I

.field private mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

.field private mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

.field private mZipSections:Lasg_com/android/apksig/apk/ApkUtils$ZipSections;


# direct methods
.method public constructor <init>(Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;II)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "apk",
            "zipSections",
            "minSdkVersion",
            "maxSdkVersion"
        }
    .end annotation

    .line 645
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 627
    sget-object v0, Lasg_com/android/apksig/util/RunnablesExecutor;->SINGLE_THREADED:Lasg_com/android/apksig/util/RunnablesExecutor;

    iput-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    const v0, -0xfac9740

    .line 635
    iput v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mBlockId:I

    const/4 v0, 0x1

    .line 636
    iput-boolean v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mFullVerification:Z

    .line 637
    invoke-static {}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m()Ljava/util/OptionalInt;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    .line 646
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mApk:Lasg_com/android/apksig/util/DataSource;

    .line 647
    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mZipSections:Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    .line 648
    iput p3, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mMinSdkVersion:I

    .line 649
    iput p4, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mMaxSdkVersion:I

    return-void
.end method

.method public constructor <init>(Ljava/nio/ByteBuffer;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "apkSignatureSchemeV3Block"
        }
    .end annotation

    .line 660
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 627
    sget-object v0, Lasg_com/android/apksig/util/RunnablesExecutor;->SINGLE_THREADED:Lasg_com/android/apksig/util/RunnablesExecutor;

    iput-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    const v0, -0xfac9740

    .line 635
    iput v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mBlockId:I

    const/4 v0, 0x1

    .line 636
    iput-boolean v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mFullVerification:Z

    .line 637
    invoke-static {}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m()Ljava/util/OptionalInt;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    .line 661
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mApkSignatureSchemeV3Block:Ljava/nio/ByteBuffer;

    return-void
.end method


# virtual methods
.method public build()Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;
    .locals 15

    .line 741
    iget v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mBlockId:I

    const v1, -0xfac9740

    const/4 v2, 0x1

    if-eq v0, v1, :cond_1

    const v1, 0x1b93ad61

    if-ne v0, v1, :cond_0

    .line 752
    iget v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mMaxSdkVersion:I

    iput v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mMinSdkVersion:I

    const/16 v0, 0x1f

    goto :goto_0

    .line 755
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    iget v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mBlockId:I

    .line 757
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object v1, v2, v3

    .line 756
    const-string v1, "Unsupported APK Signature Scheme V3 block ID: 0x%08x"

    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 744
    :cond_1
    iget v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mMinSdkVersion:I

    const/16 v1, 0x1c

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mMinSdkVersion:I

    const/4 v0, 0x3

    .line 759
    :goto_0
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    if-nez v1, :cond_2

    .line 760
    new-instance v1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    invoke-direct {v1, v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;-><init>(I)V

    iput-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    .line 762
    :cond_2
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mContentDigestsToVerify:Ljava/util/Set;

    if-nez v0, :cond_3

    .line 763
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0, v2}, Ljava/util/HashSet;-><init>(I)V

    iput-object v0, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mContentDigestsToVerify:Ljava/util/Set;

    .line 766
    :cond_3
    new-instance v0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;

    iget-object v4, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    iget-object v5, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mApk:Lasg_com/android/apksig/util/DataSource;

    iget-object v6, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mZipSections:Lasg_com/android/apksig/apk/ApkUtils$ZipSections;

    iget-object v7, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mContentDigestsToVerify:Ljava/util/Set;

    iget-object v8, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    iget v9, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mMinSdkVersion:I

    iget v10, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mMaxSdkVersion:I

    iget v11, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mBlockId:I

    iget-object v12, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    iget-boolean v13, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mFullVerification:Z

    const/4 v14, 0x0

    move-object v3, v0

    invoke-direct/range {v3 .. v14}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;-><init>(Lasg_com/android/apksig/util/RunnablesExecutor;Lasg_com/android/apksig/util/DataSource;Lasg_com/android/apksig/apk/ApkUtils$ZipSections;Ljava/util/Set;Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;IIILjava/util/OptionalInt;ZLasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$1;)V

    .line 777
    iget-object v1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mApkSignatureSchemeV3Block:Ljava/nio/ByteBuffer;

    if-eqz v1, :cond_4

    .line 778
    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;->access$102(Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier;Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    :cond_4
    return-object v0
.end method

.method public setBlockId(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "blockId"
        }
    .end annotation

    .line 680
    iput p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mBlockId:I

    return-object p0
.end method

.method public setContentDigestsToVerify(Ljava/util/Set;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "contentDigestsToVerify"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            ">;)",
            "Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;"
        }
    .end annotation

    .line 717
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mContentDigestsToVerify:Ljava/util/Set;

    return-object p0
.end method

.method public setFullVerification(Z)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "fullVerification"
        }
    .end annotation

    .line 731
    iput-boolean p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mFullVerification:Z

    return-object p0
.end method

.method public setResult(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "result"
        }
    .end annotation

    .line 705
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mResult:Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;

    return-object p0
.end method

.method public setRotationMinSdkVersion(I)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rotationMinSdkVersion"
        }
    .end annotation

    .line 693
    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(I)Ljava/util/OptionalInt;

    move-result-object p1

    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mOptionalRotationMinSdkVersion:Ljava/util/OptionalInt;

    return-object p0
.end method

.method public setRunnablesExecutor(Lasg_com/android/apksig/util/RunnablesExecutor;)Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "executor"
        }
    .end annotation

    .line 668
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v3/V3SchemeVerifier$Builder;->mExecutor:Lasg_com/android/apksig/util/RunnablesExecutor;

    return-object p0
.end method
