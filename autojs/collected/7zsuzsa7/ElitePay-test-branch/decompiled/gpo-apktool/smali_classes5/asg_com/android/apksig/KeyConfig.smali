.class public abstract Lasg_com/android/apksig/KeyConfig;
.super Ljava/lang/Object;
.source "KeyConfig.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/KeyConfig$Kms;,
        Lasg_com/android/apksig/KeyConfig$Jca;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lasg_com/android/apksig/KeyConfig$1;)V
    .locals 0

    .line 27
    invoke-direct {p0}, Lasg_com/android/apksig/KeyConfig;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract match(Ljava/util/function/Function;Ljava/util/function/Function;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "local",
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
.end method
