.class public Lasg_com/android/apksig/internal/pkcs7/SignerIdentifier;
.super Ljava/lang/Object;
.source "SignerIdentifier.java"


# annotations
.annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Class;
    type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
.end annotation


# instance fields
.field public issuerAndSerialNumber:Lasg_com/android/apksig/internal/pkcs7/IssuerAndSerialNumber;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public subjectKeyIdentifier:Ljava/nio/ByteBuffer;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        tagNumber = 0x0
        tagging = .enum Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->IMPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->OCTET_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lasg_com/android/apksig/internal/pkcs7/IssuerAndSerialNumber;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "issuerAndSerialNumber"
        }
    .end annotation

    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    iput-object p1, p0, Lasg_com/android/apksig/internal/pkcs7/SignerIdentifier;->issuerAndSerialNumber:Lasg_com/android/apksig/internal/pkcs7/IssuerAndSerialNumber;

    return-void
.end method
