.class public Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;
.super Ljava/lang/Object;
.source "SigningCertificateLineage.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field private mCallerConfiguredFlags:I

.field private mFlags:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1021
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1022
    invoke-static {}, Lasg_com/android/apksig/SigningCertificateLineage;->access$100()I

    move-result v0

    iput v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "flags"
        }
    .end annotation

    .line 1029
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1030
    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    return-void
.end method


# virtual methods
.method public build()Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;
    .locals 4

    .line 1145
    new-instance v0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;

    iget v1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    iget v2, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;-><init>(IILasg_com/android/apksig/SigningCertificateLineage$1;)V

    return-object v0
.end method

.method public setAuth(Z)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1115
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    or-int/lit8 v0, v0, 0x10

    iput v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    if-eqz p1, :cond_0

    .line 1117
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    or-int/lit8 p1, p1, 0x10

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    goto :goto_0

    .line 1119
    :cond_0
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    and-int/lit8 p1, p1, -0x11

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    :goto_0
    return-object p0
.end method

.method public setCallerConfiguredCapabilities(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "capabilities"
        }
    .end annotation

    .line 1135
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    invoke-static {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->access$200(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)I

    move-result v1

    not-int v1, v1

    and-int/2addr v0, v1

    .line 1136
    invoke-static {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->access$300(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)I

    move-result v1

    invoke-static {p1}, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;->access$200(Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities;)I

    move-result p1

    and-int/2addr p1, v1

    or-int/2addr p1, v0

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    return-object p0
.end method

.method public setInstalledData(Z)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1044
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    if-eqz p1, :cond_0

    .line 1046
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    or-int/lit8 p1, p1, 0x1

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    goto :goto_0

    .line 1048
    :cond_0
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    and-int/lit8 p1, p1, -0x2

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    :goto_0
    return-object p0
.end method

.method public setPermission(Z)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1080
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    if-eqz p1, :cond_0

    .line 1082
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    goto :goto_0

    .line 1084
    :cond_0
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    and-int/lit8 p1, p1, -0x5

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    :goto_0
    return-object p0
.end method

.method public setRollback(Z)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1100
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    if-eqz p1, :cond_0

    .line 1102
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    goto :goto_0

    .line 1104
    :cond_0
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    and-int/lit8 p1, p1, -0x9

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    :goto_0
    return-object p0
.end method

.method public setSharedUid(Z)Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 1061
    iget v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mCallerConfiguredFlags:I

    if-eqz p1, :cond_0

    .line 1063
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    or-int/lit8 p1, p1, 0x2

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    goto :goto_0

    .line 1065
    :cond_0
    iget p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    and-int/lit8 p1, p1, -0x3

    iput p1, p0, Lasg_com/android/apksig/SigningCertificateLineage$SignerCapabilities$Builder;->mFlags:I

    :goto_0
    return-object p0
.end method
