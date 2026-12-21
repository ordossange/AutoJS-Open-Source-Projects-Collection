.class final Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;
.super Ljava/lang/Object;
.source "Asn1DerEncoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "AnnotatedField"
.end annotation


# instance fields
.field private final mAnnotation:Lasg_com/android/apksig/internal/asn1/Asn1Field;

.field private final mDataType:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field private final mDerTagClass:I

.field private final mDerTagNumber:I

.field private final mElementDataType:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field private final mField:Ljava/lang/reflect/Field;

.field private final mObject:Ljava/lang/Object;

.field private final mOptional:Z

.field private final mTagClass:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

.field private final mTagging:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/reflect/Field;Lasg_com/android/apksig/internal/asn1/Asn1Field;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "obj",
            "field",
            "annotation"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;
        }
    .end annotation

    .line 359
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 360
    iput-object p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mObject:Ljava/lang/Object;

    .line 361
    iput-object p2, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mField:Ljava/lang/reflect/Field;

    .line 362
    iput-object p3, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mAnnotation:Lasg_com/android/apksig/internal/asn1/Asn1Field;

    .line 363
    invoke-interface {p3}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->type()Lasg_com/android/apksig/internal/asn1/Asn1Type;

    move-result-object p1

    iput-object p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mDataType:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 364
    invoke-interface {p3}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->elementType()Lasg_com/android/apksig/internal/asn1/Asn1Type;

    move-result-object p2

    iput-object p2, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mElementDataType:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 366
    invoke-interface {p3}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->cls()Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    move-result-object p2

    .line 367
    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->AUTOMATIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const/4 v1, -0x1

    if-ne p2, v0, :cond_1

    .line 368
    invoke-interface {p3}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagNumber()I

    move-result p2

    if-eq p2, v1, :cond_0

    .line 369
    sget-object p2, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->CONTEXT_SPECIFIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    goto :goto_0

    .line 371
    :cond_0
    sget-object p2, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->UNIVERSAL:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    .line 374
    :cond_1
    :goto_0
    iput-object p2, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mTagClass:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    .line 375
    invoke-static {p2}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->getTagClass(Lasg_com/android/apksig/internal/asn1/Asn1TagClass;)I

    move-result p2

    iput p2, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mDerTagClass:I

    .line 378
    invoke-interface {p3}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagNumber()I

    move-result p2

    if-eq p2, v1, :cond_2

    .line 379
    invoke-interface {p3}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagNumber()I

    move-result p1

    goto :goto_2

    .line 380
    :cond_2
    sget-object p2, Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    if-eq p1, p2, :cond_4

    sget-object p2, Lasg_com/android/apksig/internal/asn1/Asn1Type;->ANY:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    if-ne p1, p2, :cond_3

    goto :goto_1

    .line 383
    :cond_3
    invoke-static {p1}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->getTagNumber(Lasg_com/android/apksig/internal/asn1/Asn1Type;)I

    move-result p1

    goto :goto_2

    :cond_4
    :goto_1
    const/4 p1, -0x1

    .line 385
    :goto_2
    iput p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mDerTagNumber:I

    .line 387
    invoke-interface {p3}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagging()Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    move-result-object p1

    iput-object p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mTagging:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    .line 388
    sget-object p2, Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->EXPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    if-eq p1, p2, :cond_5

    sget-object p2, Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->IMPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    if-ne p1, p2, :cond_6

    .line 389
    :cond_5
    invoke-interface {p3}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagNumber()I

    move-result p2

    if-eq p2, v1, :cond_7

    .line 394
    :cond_6
    invoke-interface {p3}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->optional()Z

    move-result p1

    iput-boolean p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mOptional:Z

    return-void

    .line 390
    :cond_7
    new-instance p2, Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Tag number must be specified when tagging mode is "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public getAnnotation()Lasg_com/android/apksig/internal/asn1/Asn1Field;
    .locals 1

    .line 402
    iget-object v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mAnnotation:Lasg_com/android/apksig/internal/asn1/Asn1Field;

    return-object v0
.end method

.method public getField()Ljava/lang/reflect/Field;
    .locals 1

    .line 398
    iget-object v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mField:Ljava/lang/reflect/Field;

    return-object v0
.end method

.method public toDer()[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;
        }
    .end annotation

    .line 406
    iget-object v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mObject:Ljava/lang/Object;

    iget-object v1, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mField:Ljava/lang/reflect/Field;

    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder;->access$100(Ljava/lang/Object;Ljava/lang/reflect/Field;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    .line 408
    iget-boolean v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mOptional:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 411
    :cond_0
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;

    const-string v1, "Required field not set"

    invoke-direct {v0, v1}, Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 414
    :cond_1
    iget-object v1, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mDataType:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    iget-object v2, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mElementDataType:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    invoke-static {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$JavaToDerConverter;->toDer(Ljava/lang/Object;Lasg_com/android/apksig/internal/asn1/Asn1Type;Lasg_com/android/apksig/internal/asn1/Asn1Type;)[B

    move-result-object v0

    .line 415
    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$1;->$SwitchMap$asg_com$android$apksig$internal$asn1$Asn1Tagging:[I

    iget-object v2, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mTagging:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    invoke-virtual {v2}, Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_6

    const/4 v3, 0x2

    const/4 v4, 0x0

    if-eq v1, v3, :cond_5

    const/4 v2, 0x3

    if-ne v1, v2, :cond_4

    .line 421
    aget-byte v1, v0, v4

    invoke-static {v1}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->getTagNumber(B)I

    move-result v1

    const/16 v2, 0x1f

    if-eq v1, v2, :cond_3

    .line 425
    iget v1, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mDerTagNumber:I

    if-ge v1, v2, :cond_2

    .line 429
    aget-byte v2, v0, v4

    invoke-static {v2, v1}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->setTagNumber(BI)B

    move-result v1

    aput-byte v1, v0, v4

    .line 430
    iget v2, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mDerTagClass:I

    invoke-static {v1, v2}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->setTagClass(BI)B

    move-result v1

    aput-byte v1, v0, v4

    return-object v0

    .line 426
    :cond_2
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported high tag number: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mDerTagNumber:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 423
    :cond_3
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;

    const-string v1, "High-tag-number form not supported"

    invoke-direct {v0, v1}, Lasg_com/android/apksig/internal/asn1/Asn1EncodingException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 433
    :cond_4
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unknown tagging mode: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mTagging:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 419
    :cond_5
    iget v1, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mDerTagClass:I

    iget v3, p0, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder$AnnotatedField;->mDerTagNumber:I

    new-array v5, v2, [[B

    aput-object v0, v5, v4

    invoke-static {v1, v2, v3, v5}, Lasg_com/android/apksig/internal/asn1/Asn1DerEncoder;->access$200(IZI[[B)[B

    move-result-object v0

    :cond_6
    return-object v0
.end method
