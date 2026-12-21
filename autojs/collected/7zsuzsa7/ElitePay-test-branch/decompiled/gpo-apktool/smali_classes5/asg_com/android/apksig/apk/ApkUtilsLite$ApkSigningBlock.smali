.class public Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;
.super Ljava/lang/Object;
.source "ApkUtilsLite.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/apk/ApkUtilsLite;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ApkSigningBlock"
.end annotation


# instance fields
.field private final mContents:Lasg_com/android/apksig/util/DataSource;

.field private final mStartOffsetInApk:J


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

    .line 168
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 169
    iput-wide p1, p0, Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;->mStartOffsetInApk:J

    .line 170
    iput-object p3, p0, Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;->mContents:Lasg_com/android/apksig/util/DataSource;

    return-void
.end method


# virtual methods
.method public getContents()Lasg_com/android/apksig/util/DataSource;
    .locals 1

    .line 185
    iget-object v0, p0, Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;->mContents:Lasg_com/android/apksig/util/DataSource;

    return-object v0
.end method

.method public getStartOffset()J
    .locals 2

    .line 177
    iget-wide v0, p0, Lasg_com/android/apksig/apk/ApkUtilsLite$ApkSigningBlock;->mStartOffsetInApk:J

    return-wide v0
.end method
