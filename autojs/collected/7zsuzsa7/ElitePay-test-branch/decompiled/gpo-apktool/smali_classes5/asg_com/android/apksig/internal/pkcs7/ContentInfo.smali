.class public Lasg_com/android/apksig/internal/pkcs7/ContentInfo;
.super Ljava/lang/Object;
.source "ContentInfo.java"


# annotations
.annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Class;
    type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
.end annotation


# instance fields
.field public content:Lasg_com/android/apksig/internal/asn1/Asn1OpaqueObject;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x2
        tagNumber = 0x0
        tagging = .enum Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->EXPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->ANY:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public contentType:Ljava/lang/String;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x1
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->OBJECT_IDENTIFIER:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
