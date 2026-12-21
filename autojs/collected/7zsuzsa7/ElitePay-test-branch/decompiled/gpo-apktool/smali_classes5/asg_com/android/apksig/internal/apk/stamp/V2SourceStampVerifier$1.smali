.class Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampVerifier$1;
.super Ljava/lang/Object;
.source "V2SourceStampVerifier.java"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampVerifier;->getApkDigests(Ljava/util/Map;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lasg_com/android/apksig/internal/util/Pair<",
        "Ljava/lang/Integer;",
        "[B>;>;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 151
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Lasg_com/android/apksig/internal/util/Pair;Lasg_com/android/apksig/internal/util/Pair;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "pair1",
            "pair2"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "Ljava/lang/Integer;",
            "[B>;",
            "Lasg_com/android/apksig/internal/util/Pair<",
            "Ljava/lang/Integer;",
            "[B>;)I"
        }
    .end annotation

    .line 154
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {p2}, Lasg_com/android/apksig/internal/util/Pair;->getFirst()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    sub-int/2addr p1, p2

    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "pair1",
            "pair2"
        }
    .end annotation

    .line 151
    check-cast p1, Lasg_com/android/apksig/internal/util/Pair;

    check-cast p2, Lasg_com/android/apksig/internal/util/Pair;

    invoke-virtual {p0, p1, p2}, Lasg_com/android/apksig/internal/apk/stamp/V2SourceStampVerifier$1;->compare(Lasg_com/android/apksig/internal/util/Pair;Lasg_com/android/apksig/internal/util/Pair;)I

    move-result p1

    return p1
.end method
