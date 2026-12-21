.class public Lasg_com/android/apksig/internal/x509/TBSCertificate;
.super Ljava/lang/Object;
.source "TBSCertificate.java"


# annotations
.annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Class;
    type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
.end annotation


# instance fields
.field public extensions:Ljava/util/List;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x9
        optional = true
        tagNumber = 0x3
        tagging = .enum Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->EXPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE_OF:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lasg_com/android/apksig/internal/x509/Extension;",
            ">;"
        }
    .end annotation
.end field

.field public issuer:Lasg_com/android/apksig/internal/x509/Name;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x3
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public issuerUniqueID:Ljava/nio/ByteBuffer;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x7
        optional = true
        tagNumber = 0x1
        tagging = .enum Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->IMPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->BIT_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public serialNumber:Ljava/math/BigInteger;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x1
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->INTEGER:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public signatureAlgorithm:Lasg_com/android/apksig/internal/pkcs7/AlgorithmIdentifier;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x2
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public subject:Lasg_com/android/apksig/internal/x509/Name;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x5
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public subjectPublicKeyInfo:Lasg_com/android/apksig/internal/x509/SubjectPublicKeyInfo;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x6
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public subjectUniqueID:Ljava/nio/ByteBuffer;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x8
        optional = true
        tagNumber = 0x2
        tagging = .enum Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->IMPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->BIT_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public validity:Lasg_com/android/apksig/internal/x509/Validity;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x4
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public version:I
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x0
        tagNumber = 0x0
        tagging = .enum Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->EXPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->INTEGER:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
