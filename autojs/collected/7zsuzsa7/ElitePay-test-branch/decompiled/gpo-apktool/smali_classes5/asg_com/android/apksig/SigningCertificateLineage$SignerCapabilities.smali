.class public Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;
.super Ljava/lang/Object;
.source "SigningCertificateLineage.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/SigningCertificateLineage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SignerCapabilities"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;
    }
.end annotation


# instance fields
.field private final mCallerConfiguredFlags:I

.field private final mFlags:I


# direct methods
.method private constructor <init>(I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "flags"
        }
    .end annotation

    const/4 v0, 0x0

    .line 946
    invoke-direct {p0, p1, v0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;-><init>(II)V

    return-void
.end method

.method private constructor <init>(II)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "flags",
            "callerConfiguredFlags"
        }
    .end annotation

    .line 949
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 950
    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    .line 951
    iput p2, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mCallerConfiguredFlags:I

    return-void
.end method

.method synthetic constructor <init>(IILasg_com/android/apksig/SigningCertificateLineage$1;)V
    .locals 0

    .line 940
    invoke-direct {p0, p1, p2}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;-><init>(II)V

    return-void
.end method

.method static synthetic access$000(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)I
    .locals 0

    .line 940
    invoke-direct {p0}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->getFlags()I

    move-result p0

    return p0
.end method

.method static synthetic access$200(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)I
    .locals 0

    .line 940
    iget p0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mCallerConfiguredFlags:I

    return p0
.end method

.method static synthetic access$300(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)I
    .locals 0

    .line 940
    iget p0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    return p0
.end method

.method private getFlags()I
    .locals 1

    .line 955
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    return v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "other"
        }
    .end annotation

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    .line 965
    :cond_0
    instance-of v1, p1, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    .line 967
    :cond_1
    iget v1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    check-cast p1, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    iget p1, p1, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    if-ne v1, p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public hasAuth()Z
    .locals 1

    .line 1007
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    and-int/lit8 v0, v0, 0x10

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public hasInstalledData()Z
    .locals 2

    .line 979
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method public hasPermission()Z
    .locals 1

    .line 993
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public hasRollback()Z
    .locals 1

    .line 1000
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public hasSharedUid()Z
    .locals 1

    .line 986
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 1

    .line 972
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->mFlags:I

    mul-int/lit8 v0, v0, 0x1f

    return v0
.end method
