.class public Lasg_com/android/apksig/internal/pkcs7/EncapsulatedContentInfo;
.super Ljava/lang/Object;
.source "EncapsulatedContentInfo.java"


# annotations
.annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Class;
    type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
.end annotation


# instance fields
.field public content:Ljava/nio/ByteBuffer;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x1
        optional = true
        tagNumber = 0x0
        tagging = .enum Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->EXPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->OCTET_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public contentType:Ljava/lang/String;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x0
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->OBJECT_IDENTIFIER:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "contentTypeOid"
        }
    .end annotation

    .line 43
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    iput-object p1, p0, Lasg_com/android/apksig/internal/pkcs7/EncapsulatedContentInfo;->contentType:Ljava/lang/String;

    return-void
.end method
