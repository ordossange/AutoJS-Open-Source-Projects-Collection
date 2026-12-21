.class public final synthetic Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticLambda6;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/ToIntFunction;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final applyAsInt(Ljava/lang/Object;)I
    .locals 0

    .line 0
    check-cast p1, Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;

    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier;->lambda$verify$0(Lasg_com/android/apksig/internal/apk/ApkSigningBlockUtils$Result$SignerInfo;)I

    move-result p1

    return p1
.end method
