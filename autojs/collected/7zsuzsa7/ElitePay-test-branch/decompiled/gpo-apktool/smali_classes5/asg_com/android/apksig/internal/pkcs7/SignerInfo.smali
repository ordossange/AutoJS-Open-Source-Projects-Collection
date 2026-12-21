.class public Lasg_com/android/apksig/internal/pkcs7/SignerInfo;
.super Ljava/lang/Object;
.source "SignerInfo.java"


# annotations
.annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Class;
    type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
.end annotation


# instance fields
.field public digestAlgorithm:Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x2
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public sid:Lasg_com/android/apksig/internal/pkcs7/SignerIdentifier;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x1
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public signature:Ljava/nio/ByteBuffer;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x5
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->OCTET_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public signatureAlgorithm:Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x4
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public signedAttrs:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x3
        optional = true
        tagNumber = 0x0
        tagging = .enum Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->IMPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SET_OF:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public unsignedAttrs:Ljava/util/List;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x6
        optional = true
        tagNumber = 0x1
        tagging = .enum Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->IMPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SET_OF:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/pkcs7/Attribute;",
            ">;"
        }
    .end annotation
.end field

.field public version:I
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x0
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->INTEGER:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
