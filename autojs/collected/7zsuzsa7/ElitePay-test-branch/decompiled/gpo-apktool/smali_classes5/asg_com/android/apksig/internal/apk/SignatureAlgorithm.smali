.class public final enum Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;
.super Ljava/lang/Enum;
.source "SignatureAlgorithm.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum DETDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum DSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum ECDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum ECDSA_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum RSA_PKCS1_V1_5_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum RSA_PKCS1_V1_5_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum RSA_PSS_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum RSA_PSS_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum VERITY_DSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum VERITY_ECDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

.field public static final enum VERITY_RSA_PKCS1_V1_5_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;


# instance fields
.field private final mContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

.field private final mId:I

.field private final mJcaKeyAlgorithm:Ljava/lang/String;

.field private final mJcaSigAlgMinSdkVersion:I

.field private final mJcaSignatureAlgAndParams:Lasg_com/android/apksig/internal/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lasg_com/android/apksig/internal/util/Pair<",
            "Ljava/lang/String;",
            "+",
            "Ljava/security/spec/AlgorithmParameterSpec;",
            ">;"
        }
    .end annotation
.end field

.field private final mMinSdkVersion:I


# direct methods
.method private static synthetic $values()[Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;
    .locals 3

    const/16 v0, 0xb

    .line 28
    new-array v0, v0, [Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PSS_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PSS_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PKCS1_V1_5_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PKCS1_V1_5_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->ECDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->ECDSA_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->DSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->DETDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/4 v2, 0x7

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->VERITY_RSA_PKCS1_V1_5_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/16 v2, 0x8

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->VERITY_ECDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/16 v2, 0x9

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->VERITY_DSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    const/16 v2, 0xa

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 23

    .line 34
    new-instance v9, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v4, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    new-instance v0, Ljava/security/spec/PSSParameterSpec;

    sget-object v13, Ljava/security/spec/MGF1ParameterSpec;->SHA256:Ljava/security/spec/MGF1ParameterSpec;

    const/16 v14, 0x20

    const/4 v15, 0x1

    const-string v11, "SHA-256"

    const-string v12, "MGF1"

    move-object v10, v0

    invoke-direct/range {v10 .. v15}, Ljava/security/spec/PSSParameterSpec;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;II)V

    .line 38
    const-string v1, "SHA256withRSA/PSS"

    invoke-static {v1, v0}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v6

    const/16 v7, 0x18

    const/16 v8, 0x17

    const-string v1, "RSA_PSS_WITH_SHA256"

    const/4 v2, 0x0

    const/16 v3, 0x101

    const-string v5, "RSA"

    move-object v0, v9

    invoke-direct/range {v0 .. v8}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v9, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PSS_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 48
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v14, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA512:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    new-instance v7, Ljava/security/spec/PSSParameterSpec;

    sget-object v4, Ljava/security/spec/MGF1ParameterSpec;->SHA512:Ljava/security/spec/MGF1ParameterSpec;

    const/16 v5, 0x40

    const/4 v6, 0x1

    const-string v2, "SHA-512"

    const-string v3, "MGF1"

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, Ljava/security/spec/PSSParameterSpec;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;II)V

    .line 52
    const-string v1, "SHA512withRSA/PSS"

    invoke-static {v1, v7}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v16

    const/16 v17, 0x18

    const/16 v18, 0x17

    const-string v11, "RSA_PSS_WITH_SHA512"

    const/4 v12, 0x1

    const/16 v13, 0x102

    const-string v15, "RSA"

    move-object v10, v0

    invoke-direct/range {v10 .. v18}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PSS_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 60
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v5, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 64
    const-string v10, "SHA256withRSA"

    const/4 v11, 0x0

    invoke-static {v10, v11}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v7

    const/16 v8, 0x18

    const/4 v9, 0x1

    const-string v2, "RSA_PKCS1_V1_5_WITH_SHA256"

    const/4 v3, 0x2

    const/16 v4, 0x103

    const-string v6, "RSA"

    move-object v1, v0

    invoke-direct/range {v1 .. v9}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PKCS1_V1_5_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 69
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v16, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA512:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    const-string v1, "SHA512withRSA"

    .line 73
    invoke-static {v1, v11}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v18

    const/16 v19, 0x18

    const/16 v20, 0x1

    const-string v13, "RSA_PKCS1_V1_5_WITH_SHA512"

    const/4 v14, 0x3

    const/16 v15, 0x104

    const-string v17, "RSA"

    move-object v12, v0

    invoke-direct/range {v12 .. v20}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->RSA_PKCS1_V1_5_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 78
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v5, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 82
    const-string v12, "SHA256withECDSA"

    invoke-static {v12, v11}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v7

    const/16 v9, 0xb

    const-string v2, "ECDSA_WITH_SHA256"

    const/4 v3, 0x4

    const/16 v4, 0x201

    const-string v6, "EC"

    move-object v1, v0

    invoke-direct/range {v1 .. v9}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->ECDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 87
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v17, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA512:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    const-string v1, "SHA512withECDSA"

    .line 91
    invoke-static {v1, v11}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v19

    const/16 v20, 0x18

    const/16 v21, 0xb

    const-string v14, "ECDSA_WITH_SHA512"

    const/4 v15, 0x5

    const/16 v16, 0x202

    const-string v18, "EC"

    move-object v13, v0

    invoke-direct/range {v13 .. v21}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->ECDSA_WITH_SHA512:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 96
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v5, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 100
    const-string v13, "SHA256withDSA"

    invoke-static {v13, v11}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v7

    const/4 v9, 0x1

    const-string v2, "DSA_WITH_SHA256"

    const/4 v3, 0x6

    const/16 v4, 0x301

    const-string v6, "DSA"

    move-object v1, v0

    invoke-direct/range {v1 .. v9}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->DSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 108
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v18, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    const-string v1, "SHA256withDetDSA"

    .line 112
    invoke-static {v1, v11}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v20

    const/16 v21, 0x18

    const/16 v22, 0x1

    const-string v15, "DETDSA_WITH_SHA256"

    const/16 v16, 0x7

    const/16 v17, 0x301

    const-string v19, "DSA"

    move-object v14, v0

    invoke-direct/range {v14 .. v22}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->DETDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 121
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v5, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->VERITY_CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 125
    invoke-static {v10, v11}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v7

    const/16 v8, 0x1c

    const-string v2, "VERITY_RSA_PKCS1_V1_5_WITH_SHA256"

    const/16 v3, 0x8

    const/16 v4, 0x421

    const-string v6, "RSA"

    move-object v1, v0

    invoke-direct/range {v1 .. v9}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->VERITY_RSA_PKCS1_V1_5_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 134
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v18, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->VERITY_CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 138
    invoke-static {v12, v11}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v20

    const/16 v21, 0x1c

    const/16 v22, 0xb

    const-string v15, "VERITY_ECDSA_WITH_SHA256"

    const/16 v16, 0x9

    const/16 v17, 0x423

    const-string v19, "EC"

    move-object v14, v0

    invoke-direct/range {v14 .. v22}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->VERITY_ECDSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 147
    new-instance v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    sget-object v5, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->VERITY_CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 151
    invoke-static {v13, v11}, Lasg_com/android/apksig/internal/util/Pair;->of(Ljava/lang/Object;Ljava/lang/Object;)Lasg_com/android/apksig/internal/util/Pair;

    move-result-object v7

    const-string v2, "VERITY_DSA_WITH_SHA256"

    const/16 v3, 0xa

    const/16 v4, 0x425

    const-string v6, "DSA"

    move-object v1, v0

    invoke-direct/range {v1 .. v9}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;-><init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->VERITY_DSA_WITH_SHA256:Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    .line 28
    invoke-static {}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->$values()[Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v0

    sput-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->$VALUES:[Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IILasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;Ljava/lang/String;Lasg_com/android/apksig/internal/util/Pair;II)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "$enum$name",
            "$enum$ordinal",
            "id",
            "contentDigestAlgorithm",
            "jcaKeyAlgorithm",
            "jcaSignatureAlgAndParams",
            "minSdkVersion",
            "jcaSigAlgMinSdkVersion"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;",
            "Ljava/lang/String;",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "Ljava/lang/String;",
            "+",
            "Ljava/security/spec/AlgorithmParameterSpec;",
            ">;II)V"
        }
    .end annotation

    .line 167
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 168
    iput p3, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mId:I

    .line 169
    iput-object p4, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    .line 170
    iput-object p5, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mJcaKeyAlgorithm:Ljava/lang/String;

    .line 171
    iput-object p6, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mJcaSignatureAlgAndParams:Lasg_com/android/apksig/internal/util/Pair;

    .line 172
    iput p7, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mMinSdkVersion:I

    .line 173
    iput p8, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mJcaSigAlgMinSdkVersion:I

    return-void
.end method

.method public static findById(I)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "id"
        }
    .end annotation

    .line 217
    invoke-static {}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->values()[Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    .line 218
    invoke-virtual {v3}, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->getId()I

    move-result v4

    if-ne v4, p0, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .line 28
    const-class v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    return-object p0
.end method

.method public static values()[Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;
    .locals 1

    .line 28
    sget-object v0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->$VALUES:[Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    invoke-virtual {v0}, [Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;

    return-object v0
.end method


# virtual methods
.method public getContentDigestAlgorithm()Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;
    .locals 1

    .line 187
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mContentDigestAlgorithm:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    return-object v0
.end method

.method public getId()I
    .locals 1

    .line 180
    iget v0, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mId:I

    return v0
.end method

.method public getJcaKeyAlgorithm()Ljava/lang/String;
    .locals 1

    .line 194
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mJcaKeyAlgorithm:Ljava/lang/String;

    return-object v0
.end method

.method public getJcaSigAlgMinSdkVersion()I
    .locals 1

    .line 213
    iget v0, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mJcaSigAlgMinSdkVersion:I

    return v0
.end method

.method public getJcaSignatureAlgorithmAndParams()Lasg_com/android/apksig/internal/util/Pair;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "Ljava/lang/String;",
            "+",
            "Ljava/security/spec/AlgorithmParameterSpec;",
            ">;"
        }
    .end annotation

    .line 202
    iget-object v0, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mJcaSignatureAlgAndParams:Lasg_com/android/apksig/internal/util/Pair;

    return-object v0
.end method

.method public getMinSdkVersion()I
    .locals 1

    .line 206
    iget v0, p0, Lasg_com/android/apksig/internal/apk/SignatureAlgorithm;->mMinSdkVersion:I

    return v0
.end method
