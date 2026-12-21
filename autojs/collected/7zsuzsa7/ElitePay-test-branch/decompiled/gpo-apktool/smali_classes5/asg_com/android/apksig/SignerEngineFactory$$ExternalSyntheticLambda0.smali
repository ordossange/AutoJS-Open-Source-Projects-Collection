.class public final synthetic Lasg_com/android/apksig/SignerEngineFactory$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic f$0:Ljava/lang/String;

.field public final synthetic f$1:Ljava/security/spec/AlgorithmParameterSpec;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lasg_com/android/apksig/SignerEngineFactory$$ExternalSyntheticLambda0;->f$0:Ljava/lang/String;

    iput-object p2, p0, Lasg_com/android/apksig/SignerEngineFactory$$ExternalSyntheticLambda0;->f$1:Ljava/security/spec/AlgorithmParameterSpec;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 0
    iget-object v0, p0, Lasg_com/android/apksig/SignerEngineFactory$$ExternalSyntheticLambda0;->f$0:Ljava/lang/String;

    iget-object v1, p0, Lasg_com/android/apksig/SignerEngineFactory$$ExternalSyntheticLambda0;->f$1:Ljava/security/spec/AlgorithmParameterSpec;

    check-cast p1, Lasg_com/android/apksig/KeyConfig$Jca;

    invoke-static {v0, v1, p1}, Lasg_com/android/apksig/SignerEngineFactory;->lambda$getImplementation$0(Ljava/lang/String;Ljava/security/spec/AlgorithmParameterSpec;Lasg_com/android/apksig/KeyConfig$Jca;)Lasg_com/android/apksig/SignerEngine;

    move-result-object p1

    return-object p1
.end method
