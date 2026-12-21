.class public final synthetic Lasg_com/android/apksig/DefaultApkSignerEngine$Builder$$ExternalSyntheticLambda1;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/util/Comparator;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 0
    check-cast p1, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    check-cast p2, Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;

    invoke-static {p1, p2}, Lasg_com/android/apksig/DefaultApkSignerEngine$Builder;->lambda$setTargetedSignerConfigs$0(Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;Lasg_com/android/apksig/DefaultApkSignerEngine$SignerConfig;)I

    move-result p1

    return p1
.end method
