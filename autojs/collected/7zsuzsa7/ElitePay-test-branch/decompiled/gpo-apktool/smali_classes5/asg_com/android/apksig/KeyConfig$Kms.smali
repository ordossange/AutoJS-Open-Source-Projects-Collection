.class public Lasg_com/android/apksig/KeyConfig$Kms;
.super Lasg_com/android/apksig/KeyConfig;
.source "KeyConfig.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/KeyConfig;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Kms"
.end annotation


# instance fields
.field public final keyAlias:Ljava/lang/String;

.field public final kmsType:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "kmsType",
            "keyAlias"
        }
    .end annotation

    const/4 v0, 0x0

    .line 60
    invoke-direct {p0, v0}, Lasg_com/android/apksig/KeyConfig;-><init>(Lasg_com/android/apksig/KeyConfig$1;)V

    .line 61
    iput-object p1, p0, Lasg_com/android/apksig/KeyConfig$Kms;->kmsType:Ljava/lang/String;

    .line 62
    iput-object p2, p0, Lasg_com/android/apksig/KeyConfig$Kms;->keyAlias:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public match(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "jca",
            "kms"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/function/Function<",
            "Lasg_com/android/apksig/KeyConfig$Jca;",
            "TT;>;",
            "Ljava/util/function/Function<",
            "Lasg_com/android/apksig/KeyConfig$Kms;",
            "TT;>;)TT;"
        }
    .end annotation

    .line 57
    invoke-static {p2, p0}, Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticApiModelOutline0;->m(Ljava/util/function/Function;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
