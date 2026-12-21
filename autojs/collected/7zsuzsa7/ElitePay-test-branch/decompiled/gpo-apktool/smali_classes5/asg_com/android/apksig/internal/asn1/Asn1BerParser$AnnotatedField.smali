.class final Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;
.super Ljava/lang/Object;
.source "Asn1BerParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lasg_com/android/apksig/internal/asn1/Asn1BerParser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "AnnotatedField"
.end annotation


# instance fields
.field private final mAnnotation:Lasg_com/android/apksig/internal/asn1/Asn1Field;

.field private final mBerTagClass:I

.field private final mBerTagNumber:I

.field private final mDataType:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field private final mField:Ljava/lang/reflect/Field;

.field private final mOptional:Z

.field private final mTagClass:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

.field private final mTagging:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;


# direct methods
.method public constructor <init>(Ljava/lang/reflect/Field;Lasg_com/android/apksig/internal/asn1/Asn1Field;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "field",
            "annotation"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/internal/asn1/Asn1DecodingException;
        }
    .end annotation

    .line 360
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 361
    iput-object p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mField:Ljava/lang/reflect/Field;

    .line 362
    iput-object p2, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mAnnotation:Lasg_com/android/apksig/internal/asn1/Asn1Field;

    .line 363
    invoke-interface {p2}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->type()Lasg_com/android/apksig/internal/asn1/Asn1Type;

    move-result-object p1

    iput-object p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mDataType:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 365
    invoke-interface {p2}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->cls()Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    move-result-object v0

    .line 366
    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->AUTOMATIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    const/4 v2, -0x1

    if-ne v0, v1, :cond_1

    .line 367
    invoke-interface {p2}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagNumber()I

    move-result v0

    if-eq v0, v2, :cond_0

    .line 368
    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->CONTEXT_SPECIFIC:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    goto :goto_0

    .line 370
    :cond_0
    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1TagClass;->UNIVERSAL:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    .line 373
    :cond_1
    :goto_0
    iput-object v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mTagClass:Lasg_com/android/apksig/internal/asn1/Asn1TagClass;

    .line 374
    invoke-static {v0}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->getTagClass(Lasg_com/android/apksig/internal/asn1/Asn1TagClass;)I

    move-result v0

    iput v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagClass:I

    .line 377
    invoke-interface {p2}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagNumber()I

    move-result v0

    if-eq v0, v2, :cond_2

    .line 378
    invoke-interface {p2}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagNumber()I

    move-result p1

    goto :goto_2

    .line 379
    :cond_2
    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    if-eq p1, v0, :cond_4

    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->ANY:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    if-ne p1, v0, :cond_3

    goto :goto_1

    .line 382
    :cond_3
    invoke-static {p1}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->getTagNumber(Lasg_com/android/apksig/internal/asn1/Asn1Type;)I

    move-result p1

    goto :goto_2

    :cond_4
    :goto_1
    const/4 p1, -0x1

    .line 384
    :goto_2
    iput p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagNumber:I

    .line 386
    invoke-interface {p2}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagging()Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    move-result-object p1

    iput-object p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mTagging:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    .line 387
    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->EXPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    if-eq p1, v0, :cond_5

    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->IMPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    if-ne p1, v0, :cond_6

    .line 388
    :cond_5
    invoke-interface {p2}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->tagNumber()I

    move-result v0

    if-eq v0, v2, :cond_7

    .line 393
    :cond_6
    invoke-interface {p2}, Lasg_com/android/apksig/internal/asn1/Asn1Field;->optional()Z

    move-result p1

    iput-boolean p1, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mOptional:Z

    return-void

    .line 389
    :cond_7
    new-instance p2, Lasg_com/android/apksig/internal/asn1/Asn1DecodingException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Tag number must be specified when tagging mode is "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lasg_com/android/apksig/internal/asn1/Asn1DecodingException;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public getAnnotation()Lasg_com/android/apksig/internal/asn1/Asn1Field;
    .locals 1

    .line 401
    iget-object v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mAnnotation:Lasg_com/android/apksig/internal/asn1/Asn1Field;

    return-object v0
.end method

.method public getBerTagClass()I
    .locals 1

    .line 409
    iget v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagClass:I

    return v0
.end method

.method public getBerTagNumber()I
    .locals 1

    .line 413
    iget v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagNumber:I

    return v0
.end method

.method public getField()Ljava/lang/reflect/Field;
    .locals 1

    .line 397
    iget-object v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mField:Ljava/lang/reflect/Field;

    return-object v0
.end method

.method public isOptional()Z
    .locals 1

    .line 405
    iget-boolean v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mOptional:Z

    return v0
.end method

.method public setValueFrom(Lasg_com/android/apksig/internal/asn1/ber/BerDataValue;Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "dataValue",
            "obj"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lasg_com/android/apksig/internal/asn1/Asn1DecodingException;
        }
    .end annotation

    .line 417
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/asn1/ber/BerDataValue;->getTagClass()I

    move-result v0

    .line 418
    iget v1, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagNumber:I

    const/4 v2, -0x1

    const-string v3, ", but found "

    if-eq v1, v2, :cond_1

    .line 419
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/asn1/ber/BerDataValue;->getTagNumber()I

    move-result v1

    .line 420
    iget v2, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagClass:I

    if-ne v0, v2, :cond_0

    iget v2, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagNumber:I

    if-ne v1, v2, :cond_0

    goto :goto_0

    .line 421
    :cond_0
    new-instance p1, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$Asn1UnexpectedTagException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v2, "Tag mismatch. Expected: "

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagClass:I

    iget v4, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagNumber:I

    .line 423
    invoke-static {v2, v4}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->tagClassAndNumberToString(II)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 425
    invoke-static {v0, v1}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->tagClassAndNumberToString(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$Asn1UnexpectedTagException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 428
    :cond_1
    iget v1, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagClass:I

    if-ne v0, v1, :cond_3

    .line 437
    :goto_0
    iget-object v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mTagging:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Tagging;->EXPLICIT:Lasg_com/android/apksig/internal/asn1/Asn1Tagging;

    if-ne v0, v1, :cond_2

    .line 439
    :try_start_0
    invoke-virtual {p1}, Lasg_com/android/apksig/internal/asn1/ber/BerDataValue;->contentsReader()Lasg_com/android/apksig/internal/asn1/ber/BerDataValueReader;

    move-result-object p1

    invoke-interface {p1}, Lasg_com/android/apksig/internal/asn1/ber/BerDataValueReader;->readDataValue()Lasg_com/android/apksig/internal/asn1/ber/BerDataValue;

    move-result-object p1
    :try_end_0
    .catch Lasg_com/android/apksig/internal/asn1/ber/BerDataValueFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    .line 441
    new-instance p2, Lasg_com/android/apksig/internal/asn1/Asn1DecodingException;

    const-string v0, "Failed to read contents of EXPLICIT data value"

    invoke-direct {p2, v0, p1}, Lasg_com/android/apksig/internal/asn1/Asn1DecodingException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    .line 446
    :cond_2
    :goto_1
    iget-object v0, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mField:Ljava/lang/reflect/Field;

    iget-object v1, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mDataType:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    invoke-static {p2, v0, v1, p1}, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$BerToJavaConverter;->setFieldValue(Ljava/lang/Object;Ljava/lang/reflect/Field;Lasg_com/android/apksig/internal/asn1/Asn1Type;Lasg_com/android/apksig/internal/asn1/ber/BerDataValue;)V

    return-void

    .line 429
    :cond_3
    new-instance p1, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$Asn1UnexpectedTagException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "Tag mismatch. Expected class: "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$AnnotatedField;->mBerTagClass:I

    .line 431
    invoke-static {v1}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->tagClassToString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    invoke-static {v0}, Lasg_com/android/apksig/internal/asn1/ber/BerEncoding;->tagClassToString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Lasg_com/android/apksig/internal/asn1/Asn1BerParser$Asn1UnexpectedTagException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
