.class public Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;
.super Lasg_com/android/apksig/internal/apk/ApkSigResult;
.source "ApkSigningBlockUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Result"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;
    }
.end annotation


# instance fields
.field private final mErrors:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation
.end field

.field private final mWarnings:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation
.end field

.field public final signers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;",
            ">;"
        }
    .end annotation
.end field

.field public signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;


# direct methods
.method public constructor <init>(I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "signatureSchemeVersion"
        }
    .end annotation

    .line 1293
    invoke-direct {p0, p1}, Lasg_com/android/apksig/internal/apk/ApkSigResult;-><init>(I)V

    const/4 p1, 0x0

    .line 1287
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signingCertificateLineage:Lasg_com/android/apksig/SigningCertificateLineage;

    .line 1288
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    .line 1289
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->mWarnings:Ljava/util/List;

    .line 1290
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->mErrors:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public varargs addError(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "msg",
            "parameters"
        }
    .end annotation

    .line 1325
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->mErrors:Ljava/util/List;

    new-instance v1, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;

    invoke-direct {v1, p1, p2}, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;-><init>(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public varargs addWarning(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "msg",
            "parameters"
        }
    .end annotation

    .line 1329
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->mWarnings:Ljava/util/List;

    new-instance v1, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;

    invoke-direct {v1, p1, p2}, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;-><init>(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public containsErrors()Z
    .locals 3

    .line 1297
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->mErrors:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    .line 1300
    :cond_0
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    .line 1301
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 1302
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->containsErrors()Z

    move-result v2

    if-eqz v2, :cond_1

    return v1

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public containsWarnings()Z
    .locals 3

    .line 1311
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->mWarnings:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    .line 1314
    :cond_0
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    .line 1315
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->signers:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    .line 1316
    invoke-virtual {v2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;->containsWarnings()Z

    move-result v2

    if-eqz v2, :cond_1

    return v1

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public getErrors()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation

    .line 1334
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->mErrors:Ljava/util/List;

    return-object v0
.end method

.method public getWarnings()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lasg_com/android/apksig/ApkVerifier$IssueWithParams;",
            ">;"
        }
    .end annotation

    .line 1339
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result;->mWarnings:Ljava/util/List;

    return-object v0
.end method
