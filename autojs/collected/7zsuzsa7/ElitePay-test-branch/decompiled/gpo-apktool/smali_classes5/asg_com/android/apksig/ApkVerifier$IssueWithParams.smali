.class public Lasg_com/android/apksig/ApkVerifier$IssueWithParams;
.super Lasg_com/android/apksig/ApkVerificationIssue;
.source "ApkVerifier.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/ApkVerifier;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "IssueWithParams"
.end annotation


# instance fields
.field private final mIssue:Lasg_com/android/apksig/ApkVerifier$Issue;

.field private final mParams:[Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lasg_com/android/apksig/ApkVerifier$Issue;[Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "issue",
            "params"
        }
    .end annotation

    .line 3400
    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier$Issue;->access$2200(Lasg_com/android/apksig/ApkVerifier$Issue;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lasg_com/android/apksig/ApkVerificationIssue;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3401
    iput-object p1, p0, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;->mIssue:Lasg_com/android/apksig/ApkVerifier$Issue;

    .line 3402
    iput-object p2, p0, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;->mParams:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public getIssue()Lasg_com/android/apksig/ApkVerifier$Issue;
    .locals 1

    .line 3409
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;->mIssue:Lasg_com/android/apksig/ApkVerifier$Issue;

    return-object v0
.end method

.method public getParams()[Ljava/lang/Object;
    .locals 1

    .line 3416
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;->mParams:[Ljava/lang/Object;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/Object;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 3424
    iget-object v0, p0, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;->mIssue:Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {v0}, Lasg_com/android/apksig/ApkVerifier$Issue;->access$2300(Lasg_com/android/apksig/ApkVerifier$Issue;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lasg_com/android/apksig/ApkVerifier$IssueWithParams;->mParams:[Ljava/lang/Object;

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
