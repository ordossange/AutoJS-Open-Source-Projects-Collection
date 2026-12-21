.class synthetic Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite$1;
.super Ljava/lang/Object;
.source "ApkSigningBlockUtilsLite.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$asg_com$android$apksig$internal$apk$ContentDigestAlgorithm:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 236
    invoke-static {}, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->values()[Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite$1;->$SwitchMap$asg_com$android$apksig$internal$apk$ContentDigestAlgorithm:[I

    :try_start_0
    sget-object v1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite$1;->$SwitchMap$asg_com$android$apksig$internal$apk$ContentDigestAlgorithm:[I

    sget-object v1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->CHUNKED_SHA512:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v0, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtilsLite$1;->$SwitchMap$asg_com$android$apksig$internal$apk$ContentDigestAlgorithm:[I

    sget-object v1, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->VERITY_CHUNKED_SHA256:Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;

    invoke-virtual {v1}, Lasg_com/android/apksig/internal/apk/ContentDigestAlgorithm;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    return-void
.end method
