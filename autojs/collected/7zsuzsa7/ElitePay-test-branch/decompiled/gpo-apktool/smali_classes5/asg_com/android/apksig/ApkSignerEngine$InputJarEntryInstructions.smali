.class public Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;
.super Ljava/lang/Object;
.source "ApkSignerEngine.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/ApkSignerEngine;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "InputJarEntryInstructions"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;
    }
.end annotation


# instance fields
.field private final mInspectJarEntryRequest:Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;

.field private final mOutputPolicy:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;


# direct methods
.method public constructor <init>(Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "outputPolicy"
        }
    .end annotation

    const/4 v0, 0x0

    .line 367
    invoke-direct {p0, p1, v0}, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;-><init>(Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;)V

    return-void
.end method

.method public constructor <init>(Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "outputPolicy",
            "inspectJarEntryRequest"
        }
    .end annotation

    .line 379
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 380
    iput-object p1, p0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;->mOutputPolicy:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    .line 381
    iput-object p2, p0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;->mInspectJarEntryRequest:Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;

    return-void
.end method


# virtual methods
.method public getInspectJarEntryRequest()Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;
    .locals 1

    .line 396
    iget-object v0, p0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;->mInspectJarEntryRequest:Lasg_com/android/apksig/ApkSignerEngine$InspectJarEntryRequest;

    return-object v0
.end method

.method public getOutputPolicy()Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;
    .locals 1

    .line 388
    iget-object v0, p0, Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions;->mOutputPolicy:Lasg_com/android/apksig/ApkSignerEngine$InputJarEntryInstructions$OutputPolicy;

    return-object v0
.end method
