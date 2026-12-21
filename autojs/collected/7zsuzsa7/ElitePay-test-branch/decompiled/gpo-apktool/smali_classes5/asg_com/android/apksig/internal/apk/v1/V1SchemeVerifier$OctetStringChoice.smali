.class public Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier$OctetStringChoice;
.super Ljava/lang/Object;
.source "V1SchemeVerifier.java"


# annotations
.annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Class;
    type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/apk/v1/V1SchemeVerifier;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OctetStringChoice"
.end annotation


# instance fields
.field public value:[B
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->OCTET_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1560
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
