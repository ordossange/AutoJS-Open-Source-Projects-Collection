.class public final synthetic Lasg_com/android/apksig/ApkVerifier$$ExternalSyntheticLambda8;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/Predicate;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 0

    .line 0
    check-cast p1, Lasg_com/android/apksig/ApkVerifier$Issue;

    invoke-static {p1}, Lasg_com/android/apksig/ApkVerifier;->lambda$containsLineageErrors$2(Lasg_com/android/apksig/ApkVerifier$Issue;)Z

    move-result p1

    return p1
.end method
