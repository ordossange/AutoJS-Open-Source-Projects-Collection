.class Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;
.super Ljava/lang/Object;
.source "ApkSigningBlockUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "ChunkDigests"
.end annotation


# instance fields
.field private final algorithm:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

.field private final concatOfDigestsOfChunks:[B

.field private final digestOutputSize:I


# direct methods
.method private constructor <init>(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;I)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "algorithm",
            "chunkCount"
        }
    .end annotation

    .line 428
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 429
    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->algorithm:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 430
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->getChunkDigestOutputSizeBytes()I

    move-result p1

    iput p1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->digestOutputSize:I

    mul-int p1, p1, p2

    add-int/lit8 p1, p1, 0x5

    .line 431
    new-array p1, p1, [B

    iput-object p1, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->concatOfDigestsOfChunks:[B

    const/4 v0, 0x0

    const/16 v1, 0x5a

    .line 435
    aput-byte v1, p1, v0

    const/4 v0, 0x1

    .line 436
    invoke-static {p2, p1, v0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils;->access$500(I[BI)V

    return-void
.end method

.method synthetic constructor <init>(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;ILasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$1;)V
    .locals 0

    .line 423
    invoke-direct {p0, p1, p2}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;-><init>(Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;I)V

    return-void
.end method

.method static synthetic access$1000(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;)I
    .locals 0

    .line 423
    iget p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->digestOutputSize:I

    return p0
.end method

.method static synthetic access$200(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;)Ljava/security/MessageDigest;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 423
    invoke-direct {p0}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->createMessageDigest()Ljava/security/MessageDigest;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$300(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;)Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;
    .locals 0

    .line 423
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->algorithm:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    return-object p0
.end method

.method static synthetic access$400(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;)[B
    .locals 0

    .line 423
    iget-object p0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->concatOfDigestsOfChunks:[B

    return-object p0
.end method

.method static synthetic access$900(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;I)I
    .locals 0

    .line 423
    invoke-direct {p0, p1}, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->getOffset(I)I

    move-result p0

    return p0
.end method

.method private createMessageDigest()Ljava/security/MessageDigest;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 440
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->algorithm:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-virtual {v0}, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->getJcaMessageDigestAlgorithm()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v0

    return-object v0
.end method

.method private getOffset(I)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "chunkIndex"
        }
    .end annotation

    .line 444
    iget v0, p0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$ChunkDigests;->digestOutputSize:I

    mul-int p1, p1, v0

    add-int/lit8 p1, p1, 0x5

    return p1
.end method
