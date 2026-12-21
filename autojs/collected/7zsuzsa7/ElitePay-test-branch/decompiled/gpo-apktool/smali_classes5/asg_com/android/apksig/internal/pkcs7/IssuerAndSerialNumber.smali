.class public Lasg_com/android/apksig/internal/pkcs7/IssuerAndSerialNumber;
.super Ljava/lang/Object;
.source "IssuerAndSerialNumber.java"


# annotations
.annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Class;
    type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
.end annotation


# instance fields
.field public certificateSerialNumber:Ljava/math/BigInteger;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x1
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->INTEGER:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public issuer:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x0
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->ANY:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;Ljava/math/BigInteger;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "issuer",
            "certificateSerialNumber"
        }
    .end annotation

    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    iput-object p1, p0, Lasg_com/android/apksig/internal/pkcs7/IssuerAndSerialNumber;->issuer:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;

    .line 41
    iput-object p2, p0, Lasg_com/android/apksig/internal/pkcs7/IssuerAndSerialNumber;->certificateSerialNumber:Ljava/math/BigInteger;

    return-void
.end method
