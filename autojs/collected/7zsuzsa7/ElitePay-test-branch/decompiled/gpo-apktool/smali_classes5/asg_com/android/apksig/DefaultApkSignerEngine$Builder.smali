.class public Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
.super Ljava/lang/Object;
.source "DefaultApkSignerEngine.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/DefaultApkSignerEngine;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# instance fields
.field private mCreatedBy:Ljava/lang/String;

.field private mDebuggableApkPermitted:Z

.field private final mMinSdkVersion:I

.field private mOtherSignersSignaturesPreserved:Z

.field private mRotationMinSdkVersion:I

.field private mRotationTargetsDevRelease:Z

.field private mSignerConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;"
        }
    .end annotation
.end field

.field private mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

.field private mSourceStampTimestampEnabled:Z

.field private mStampSignerConfig:Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

.field private mTargetedSignerConfigs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;"
        }
    .end annotation
.end field

.field private mV1SigningEnabled:Z

.field private mV2SigningEnabled:Z

.field private mV3SigningEnabled:Z

.field private mV3SigningExplicitlyDisabled:Z

.field private mV3SigningExplicitlyEnabled:Z

.field private mVerityEnabled:Z


# direct methods
.method public constructor <init>(Ljava/util/List;I)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "signerConfigs",
            "minSdkVersion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;",
            ">;I)V"
        }
    .end annotation

    .line 1929
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 1895
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSourceStampTimestampEnabled:Z

    .line 1898
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV1SigningEnabled:Z

    .line 1899
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV2SigningEnabled:Z

    .line 1900
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningEnabled:Z

    const/16 v1, 0x21

    .line 1901
    iput v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mRotationMinSdkVersion:I

    const/4 v1, 0x0

    .line 1902
    iput-boolean v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mRotationTargetsDevRelease:Z

    .line 1903
    iput-boolean v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mVerityEnabled:Z

    .line 1904
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mDebuggableApkPermitted:Z

    .line 1906
    const-string v2, "1.0 (Android)"

    iput-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mCreatedBy:Ljava/lang/String;

    .line 1916
    iput-boolean v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningExplicitlyDisabled:Z

    .line 1917
    iput-boolean v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningExplicitlyEnabled:Z

    .line 1930
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    .line 1933
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-le v2, v0, :cond_0

    .line 1937
    iput-boolean v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningEnabled:Z

    .line 1939
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    .line 1940
    iput p2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mMinSdkVersion:I

    return-void

    .line 1931
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "At least one signer config must be provided"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method static synthetic lambda$setTargetedSignerConfigs$0(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;)I
    .locals 0

    .line 1970
    invoke-virtual {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getMinSdkVersion()I

    move-result p0

    .line 1971
    invoke-virtual {p1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getMinSdkVersion()I

    move-result p1

    sub-int/2addr p0, p1

    return p0
.end method

.method private mergeTargetedSigningConfigLineages()Lasg_com/android/apksig/SigningCertificateLineage;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 2035
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mTargetedSignerConfigs:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 2036
    invoke-virtual {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getMinSdkVersion()I

    move-result v5

    const/16 v6, 0x1c

    if-lt v5, v6, :cond_4

    .line 2044
    invoke-virtual {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getSigningCertificateLineage()Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v7

    if-nez v7, :cond_0

    .line 2050
    :try_start_0
    new-instance v7, Lasg_com/android/apksig/SigningCertificateLineage$Builder;

    new-instance v8, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig$Builder;

    .line 2053
    invoke-static {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->access$2100(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;)Lasg_com/android/apksig/KeyConfig;

    move-result-object v9

    .line 2054
    invoke-static {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->access$000(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;)Ljava/util/List;

    move-result-object v10

    invoke-interface {v10, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/security/cert/X509Certificate;

    invoke-direct {v8, v9, v10}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig$Builder;-><init>(Lasg_com/android/apksig/KeyConfig;Ljava/security/cert/X509Certificate;)V

    .line 2055
    invoke-virtual {v8}, Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig$Builder;->build()Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;

    move-result-object v8

    invoke-direct {v7, v8}, Lasg_com/android/apksig/SigningCertificateLineage$Builder;-><init>(Lasg_com/android/apksig/SigningCertificateLineage$SignerConfig;)V

    .line 2056
    invoke-virtual {v7}, Lasg_com/android/apksig/SigningCertificateLineage$Builder;->build()Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v7
    :try_end_0
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/security/SignatureException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    .line 2060
    :catch_0
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Unable to create a SignerConfig for signer from certificate "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 2062
    invoke-static {v4}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->access$000(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/security/cert/X509Certificate;

    invoke-virtual {v2}, Ljava/security/cert/X509Certificate;->getSubjectDN()Ljava/security/Principal;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    :goto_1
    const/16 v4, 0x21

    if-ge v5, v4, :cond_1

    const/16 v5, 0x1c

    :cond_1
    if-eq v5, v3, :cond_3

    if-nez v1, :cond_2

    move-object v1, v7

    goto :goto_2

    .line 2083
    :cond_2
    :try_start_1
    invoke-virtual {v1, v7}, Lasg_com/android/apksig/SigningCertificateLineage;->mergeLineageWith(Lasg_com/android/apksig/SigningCertificateLineage;)Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    :goto_2
    move v3, v5

    goto :goto_0

    :catch_1
    move-exception v0

    .line 2085
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "The provided lineage targeting SDK "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " is not in the signing history of the other targeted signing configs"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 2073
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Multiple SignerConfigs were found targeting SDK version "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 2038
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Targeted signing config is not supported prior to SDK version 28; received value "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    return-object v1
.end method

.method private setEnabledSignatureSchemes()V
    .locals 2

    .line 1948
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningExplicitlyDisabled:Z

    if-eqz v0, :cond_1

    iget-boolean v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningExplicitlyEnabled:Z

    if-nez v1, :cond_0

    goto :goto_0

    .line 1949
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Builder configured to both enable and disable APK Signature Scheme v3 signing"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    const/4 v0, 0x0

    .line 1954
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningEnabled:Z

    goto :goto_1

    .line 1955
    :cond_2
    iget-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningExplicitlyEnabled:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x1

    .line 1956
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningEnabled:Z

    :cond_3
    :goto_1
    return-void
.end method

.method private setTargetedSignerConfigs()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    .line 1970
    iget-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    new-instance v1, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder$$ExternalSyntheticLambda1;

    invoke-direct {v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder$$ExternalSyntheticLambda1;-><init>()V

    invoke-static {v0, v1}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/List;Ljava/util/Comparator;)V

    .line 1974
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mTargetedSignerConfigs:Ljava/util/List;

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1975
    :goto_0
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 1976
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    invoke-virtual {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getMinSdkVersion()I

    move-result v2

    if-lez v2, :cond_0

    .line 1977
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    invoke-interface {v2, v1, v3}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v2

    iput-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mTargetedSignerConfigs:Ljava/util/List;

    .line 1978
    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v2, v0, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    goto :goto_1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 1986
    :cond_1
    :goto_1
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    if-eqz v1, :cond_4

    .line 1987
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mTargetedSignerConfigs:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    .line 1990
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mTargetedSignerConfigs:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    invoke-virtual {v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getMinSdkVersion()I

    move-result v1

    .line 1991
    iget v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mRotationMinSdkVersion:I

    if-ge v2, v1, :cond_2

    goto :goto_2

    .line 1992
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "The rotation-min-sdk-version, "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mRotationMinSdkVersion:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", must be less than the first targeted SDK version, "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 1999
    :cond_3
    :goto_2
    :try_start_0
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    iget-object v2, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    invoke-virtual {v1, v2}, Lasg_com/android/apksig/SigningCertificateLineage;->sortSignerConfigs(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2008
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    invoke-interface {v1, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    .line 2009
    new-instance v2, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;

    .line 2011
    invoke-virtual {v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getName()Ljava/lang/String;

    move-result-object v3

    .line 2012
    invoke-virtual {v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getKeyConfig()Lasg_com/android/apksig/KeyConfig;

    move-result-object v4

    .line 2013
    invoke-virtual {v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getCertificates()Ljava/util/List;

    move-result-object v5

    .line 2014
    invoke-virtual {v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;->getDeterministicDsaSigning()Z

    move-result v1

    invoke-direct {v2, v3, v4, v5, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;-><init>(Ljava/lang/String;Lasg_com/android/apksig/KeyConfig;Ljava/util/List;Z)V

    .line 2015
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    iget v3, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mRotationMinSdkVersion:I

    invoke-virtual {v2, v1, v3}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->setLineageForMinSdkVersion(Lasg_com/android/apksig/SigningCertificateLineage;I)Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;

    .line 2017
    iget-boolean v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mRotationTargetsDevRelease:Z

    invoke-static {v2, v1}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->access$2000(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;Z)Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;

    .line 2018
    iget-object v1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mTargetedSignerConfigs:Ljava/util/List;

    invoke-virtual {v2}, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig$Builder;->build()Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    goto :goto_3

    :catch_0
    move-exception v0

    .line 2001
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Provided signer configs do not match the provided SigningCertificateLineage"

    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    .line 2020
    :cond_4
    :goto_3
    invoke-direct {p0}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mergeTargetedSigningConfigLineages()Lasg_com/android/apksig/SigningCertificateLineage;

    move-result-object v0

    iput-object v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-void
.end method


# virtual methods
.method public build()Lasg_com/android/apksig/DefaultApkSignerEngine;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/InvalidKeyException;
        }
    .end annotation

    move-object/from16 v0, p0

    .line 2101
    invoke-direct/range {p0 .. p0}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setEnabledSignatureSchemes()V

    .line 2102
    invoke-direct/range {p0 .. p0}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->setTargetedSignerConfigs()V

    .line 2105
    iget-object v1, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    .line 2106
    iget-boolean v1, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningEnabled:Z

    if-nez v1, :cond_3

    iget-object v1, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-gt v1, v2, :cond_0

    goto :goto_0

    .line 2110
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Provided multiple signers which are part of the SigningCertificateLineage, but not signing with APK Signature Scheme v3"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 2115
    :cond_1
    iget-boolean v1, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningEnabled:Z

    if-eqz v1, :cond_3

    iget-object v1, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-gt v1, v2, :cond_2

    goto :goto_0

    .line 2116
    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Multiple signing certificates provided for use with APK Signature Scheme v3 without an accompanying SigningCertificateLineage"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 2121
    :cond_3
    :goto_0
    new-instance v1, Lasg_com/android/apksig/DefaultApkSignerEngine;

    iget-object v4, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSignerConfigs:Ljava/util/List;

    iget-object v5, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mTargetedSignerConfigs:Ljava/util/List;

    iget-object v6, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mStampSignerConfig:Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    iget-object v7, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    iget-boolean v8, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSourceStampTimestampEnabled:Z

    iget v9, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mMinSdkVersion:I

    iget-boolean v10, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV1SigningEnabled:Z

    iget-boolean v11, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV2SigningEnabled:Z

    iget-boolean v12, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningEnabled:Z

    iget-boolean v13, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mVerityEnabled:Z

    iget-boolean v14, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mDebuggableApkPermitted:Z

    iget-boolean v15, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mOtherSignersSignaturesPreserved:Z

    iget-object v2, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mCreatedBy:Ljava/lang/String;

    iget-object v3, v0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    const/16 v18, 0x0

    move-object/from16 v17, v3

    move-object v3, v1

    move-object/from16 v16, v2

    invoke-direct/range {v3 .. v18}, Lasg_com/android/apksig/DefaultApkSignerEngine;-><init>(Ljava/util/List;Ljava/util/List;Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;Lasg_com/android/apksig/SigningCertificateLineage;ZIZZZZZZLjava/lang/String;Lasg_com/android/apksig/SigningCertificateLineage;Lasg_com/android/apksig/DefaultApkSignerEngine$1;)V

    return-object v1
.end method

.method public setCreatedBy(Ljava/lang/String;)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "createdBy"
        }
    .end annotation

    .line 2240
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2242
    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mCreatedBy:Ljava/lang/String;

    return-object p0
.end method

.method public setDebuggableApkPermitted(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "permitted"
        }
    .end annotation

    .line 2222
    iput-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mDebuggableApkPermitted:Z

    return-object p0
.end method

.method public setMinSdkVersionForRotation(I)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "minSdkVersion"
        }
    .end annotation

    const/16 v0, 0x21

    if-ge p1, v0, :cond_0

    const/16 p1, 0x1c

    .line 2277
    iput p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mRotationMinSdkVersion:I

    goto :goto_0

    .line 2279
    :cond_0
    iput p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mRotationMinSdkVersion:I

    :goto_0
    return-object p0
.end method

.method public setOtherSignersSignaturesPreserved(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "preserved"
        }
    .end annotation

    .line 2233
    iput-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mOtherSignersSignaturesPreserved:Z

    return-object p0
.end method

.method public setRotationTargetsDevRelease(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 2300
    iput-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mRotationTargetsDevRelease:Z

    return-object p0
.end method

.method public setSigningCertificateLineage(Lasg_com/android/apksig/SigningCertificateLineage;)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signingCertificateLineage"
        }
    .end annotation

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    .line 2254
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningEnabled:Z

    .line 2255
    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    :cond_0
    return-object p0
.end method

.method public setSourceStampSigningCertificateLineage(Lasg_com/android/apksig/SigningCertificateLineage;)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sourceStampSigningCertificateLineage"
        }
    .end annotation

    .line 2150
    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSourceStampSigningCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    return-object p0
.end method

.method public setSourceStampTimestampEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "value"
        }
    .end annotation

    .line 2159
    iput-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mSourceStampTimestampEnabled:Z

    return-object p0
.end method

.method public setStampSignerConfig(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "stampSignerConfig"
        }
    .end annotation

    .line 2140
    iput-object p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mStampSignerConfig:Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    return-object p0
.end method

.method public setV1SigningEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 2169
    iput-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV1SigningEnabled:Z

    return-object p0
.end method

.method public setV2SigningEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 2180
    iput-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV2SigningEnabled:Z

    return-object p0
.end method

.method public setV3SigningEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 2191
    iput-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningEnabled:Z

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    .line 2193
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningExplicitlyEnabled:Z

    goto :goto_0

    .line 2195
    :cond_0
    iput-boolean v0, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mV3SigningExplicitlyDisabled:Z

    :goto_0
    return-object p0
.end method

.method public setVerityEnabled(Z)Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .line 2208
    iput-boolean p1, p0, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->mVerityEnabled:Z

    return-object p0
.end method
