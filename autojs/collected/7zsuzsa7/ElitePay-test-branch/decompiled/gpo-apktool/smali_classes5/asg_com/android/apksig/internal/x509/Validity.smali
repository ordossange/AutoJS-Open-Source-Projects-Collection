.class public Lasg_com/android/apksig/internal/x509/Validity;
.super Ljava/lang/Object;
.source "Validity.java"


# annotations
.annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Class;
    type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
.end annotation


# instance fields
.field public notAfter:Lasg_com/android/apksig/internal/x509/Time;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x1
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field

.field public notBefore:Lasg_com/android/apksig/internal/x509/Time;
    .annotation runtime Lasg_com/android/apksig/internal/asn1/Asn1Field;
        index = 0x0
        type = .enum Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
