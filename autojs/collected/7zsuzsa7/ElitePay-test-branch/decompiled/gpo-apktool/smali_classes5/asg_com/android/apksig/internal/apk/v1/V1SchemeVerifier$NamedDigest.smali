.class public Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$NamedDigest;
.super Ljava/lang/Object;
.source "V1SchemeVerifier.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "NamedDigest"
.end annotation


# instance fields
.field public final digest:[B

.field public final jcaDigestAlgorithm:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/String;[B)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "jcaDigestAlgorithm",
            "digest"
        }
    .end annotation

    .line 1421
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1422
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$NamedDigest;->jcaDigestAlgorithm:Ljava/lang/String;

    .line 1423
    iput-object p2, p0, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$NamedDigest;->digest:[B

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;[BLasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$1;)V
    .locals 0

    .line 1417
    invoke-direct {p0, p1, p2}, Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$NamedDigest;-><init>(Ljava/lang/String;[B)V

    return-void
.end method
