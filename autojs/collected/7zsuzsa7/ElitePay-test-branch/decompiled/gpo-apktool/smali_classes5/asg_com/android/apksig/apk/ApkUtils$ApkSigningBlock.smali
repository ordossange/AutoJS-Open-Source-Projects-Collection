.class public Lasg_com/android/apksig/apk/ApkUtils$ApkSigningBlock;
.super Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;
.source "ApkUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/apk/ApkUtils;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ApkSigningBlock"
.end annotation


# direct methods
.method public constructor <init>(JLasg_com/android/apksig/util/DataSource;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "startOffsetInApk",
            "contents"
        }
    .end annotation

    .line 159
    invoke-direct {p0, p1, p2, p3}, Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;-><init>(JLasg_com/android/apksig/util/DataSource;)V

    return-void
.end method
