.class final LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;
.super Ljava/lang/Object;


# static fields
.field private static synthetic $SWITCH_TABLE$com$zxing$qrcode$decoder$Mode:[I = null

.field private static final ALPHANUMERIC_CHARS:[C

.field private static final GB2312_SUBSET:I = 0x1


# direct methods
.method static synthetic $dRhXB1$vUK9P3$rjO3K1$nSvS64$dTapl3$i7lQm5()[I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->$SWITCH_TABLE$com$zxing$qrcode$decoder$Mode:[I

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->values()[LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    :try_start_0
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ALPHANUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ECI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/4 v2, 0x6

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    :try_start_3
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->FNC1_FIRST_POSITION:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/16 v2, 0x8

    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    :try_start_4
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->FNC1_SECOND_POSITION:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/16 v2, 0x9

    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    :catch_4
    :try_start_5
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->HANZI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/16 v2, 0xa

    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    :catch_5
    :try_start_6
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->KANJI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/4 v2, 0x7

    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    :catch_6
    :try_start_7
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->NUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    :catch_7
    :try_start_8
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->STRUCTURED_APPEND:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    :catch_8
    :try_start_9
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->TERMINATOR:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    :catch_9
    sput-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->$SWITCH_TABLE$com$zxing$qrcode$decoder$Mode:[I

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "Dnnx"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v0

    sput-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->ALPHANUMERIC_CHARS:[C

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static decode([BLvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;",
            "LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)",
            "LvUK9P3/rjO3K1/qHTYW2/oHvWp5;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p1

    new-instance v7, LvUK9P3/rjO3K1/qHTYW2/g85cF7;

    move-object/from16 v8, p0

    invoke-direct {v7, v8}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;-><init>([B)V

    new-instance v9, Ljava/lang/StringBuilder;

    const/16 v1, 0x32

    invoke-direct {v9, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    new-instance v10, Ljava/util/ArrayList;

    const/4 v11, 0x1

    invoke-direct {v10, v11}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v1, -0x1

    const/4 v2, 0x0

    move v13, v1

    move v14, v13

    move v15, v2

    const/16 v16, 0x0

    :cond_1
    :try_start_0
    invoke-virtual {v7}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result v1

    const/4 v2, 0x4

    if-ge v1, v2, :cond_2

    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->TERMINATOR:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    :goto_1
    move-object v6, v1

    goto :goto_2

    :cond_2
    invoke-virtual {v7, v2}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v1

    invoke-static {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->forBits(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    move-result-object v1

    goto :goto_1

    :goto_2
    invoke-static {}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->$dRhXB1$vUK9P3$rjO3K1$nSvS64$dTapl3$i7lQm5()[I

    move-result-object v1

    invoke-virtual {v6}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v3

    aget v1, v1, v3

    if-eq v1, v11, :cond_b

    if-eq v1, v2, :cond_9

    const/4 v3, 0x6

    if-eq v1, v3, :cond_7

    packed-switch v1, :pswitch_data_0

    invoke-virtual {v6, v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->getCharacterCountBits(LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)I

    move-result v1

    invoke-virtual {v7, v1}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v3

    invoke-static {}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->$dRhXB1$vUK9P3$rjO3K1$nSvS64$dTapl3$i7lQm5()[I

    move-result-object v1

    invoke-virtual {v6}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v2

    aget v1, v1, v2

    const/4 v2, 0x2

    if-eq v1, v2, :cond_6

    const/4 v2, 0x3

    if-eq v1, v2, :cond_5

    const/4 v2, 0x5

    if-eq v1, v2, :cond_4

    const/4 v2, 0x7

    if-ne v1, v2, :cond_3

    invoke-static {v7, v9, v3}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->decodeKanjiSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;I)V

    goto/16 :goto_3

    :cond_3
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object v0

    throw v0

    :cond_4
    move-object v1, v7

    move-object v2, v9

    move-object/from16 v4, v16

    move-object v5, v10

    move-object v12, v6

    move-object/from16 v6, p3

    invoke-static/range {v1 .. v6}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->decodeByteSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;ILvUK9P3/rjO3K1/qHTYW2/hokzR9;Ljava/util/Collection;Ljava/util/Map;)V

    goto :goto_4

    :cond_5
    move-object v12, v6

    invoke-static {v7, v9, v3, v15}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->decodeAlphanumericSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;IZ)V

    goto :goto_4

    :cond_6
    move-object v12, v6

    invoke-static {v7, v9, v3}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->decodeNumericSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;I)V

    goto :goto_4

    :pswitch_0
    move-object v12, v6

    invoke-virtual {v7, v2}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v1

    invoke-virtual {v12, v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->getCharacterCountBits(LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)I

    move-result v2

    invoke-virtual {v7, v2}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v2

    if-ne v1, v11, :cond_c

    invoke-static {v7, v9, v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->decodeHanziSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;I)V

    goto :goto_4

    :pswitch_1
    move-object v12, v6

    move v15, v11

    goto :goto_4

    :cond_7
    move-object v12, v6

    invoke-static {v7}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->parseECIValue(LvUK9P3/rjO3K1/qHTYW2/g85cF7;)I

    move-result v1

    invoke-static {v1}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->getCharacterSetECIByValue(I)LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-result-object v16

    if-eqz v16, :cond_8

    goto :goto_4

    :cond_8
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object v0

    throw v0

    :cond_9
    move-object v12, v6

    invoke-virtual {v7}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result v1

    const/16 v2, 0x10

    if-lt v1, v2, :cond_a

    const/16 v1, 0x8

    invoke-virtual {v7, v1}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v2

    invoke-virtual {v7, v1}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v1

    move v14, v1

    move v13, v2

    goto :goto_4

    :cond_a
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object v0

    throw v0

    :cond_b
    :goto_3
    move-object v12, v6

    :cond_c
    :goto_4
    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->TERMINATOR:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    if-ne v12, v1, :cond_1

    new-instance v7, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_d

    const/4 v3, 0x0

    goto :goto_5

    :cond_d
    move-object v3, v10

    :goto_5
    if-nez p2, :cond_e

    const/4 v4, 0x0

    goto :goto_6

    :cond_e
    invoke-virtual/range {p2 .. p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->toString()Ljava/lang/String;

    move-result-object v0

    move-object v4, v0

    :goto_6
    move-object v0, v7

    move-object/from16 v1, p0

    move v5, v13

    move v6, v14

    invoke-direct/range {v0 .. v6}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;-><init>([BLjava/lang/String;Ljava/util/List;Ljava/lang/String;II)V

    return-object v7

    :catch_0
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object v0

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static decodeAlphanumericSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;IZ)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    :goto_1
    const/4 v1, 0x1

    if-gt p2, v1, :cond_7

    if-ne p2, v1, :cond_2

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result p2

    const/4 v2, 0x6

    if-lt p2, v2, :cond_1

    invoke-virtual {p0, v2}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result p0

    invoke-static {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->toAlphaNumericChar(I)C

    move-result p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0

    :cond_2
    :goto_2
    if-eqz p3, :cond_6

    :goto_3
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result p0

    if-lt v0, p0, :cond_3

    goto :goto_5

    :cond_3
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result p0

    const/16 p2, 0x25

    if-ne p0, p2, :cond_5

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result p0

    sub-int/2addr p0, v1

    if-ge v0, p0, :cond_4

    add-int/lit8 p0, v0, 0x1

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->charAt(I)C

    move-result p3

    if-ne p3, p2, :cond_4

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->deleteCharAt(I)Ljava/lang/StringBuilder;

    goto :goto_4

    :cond_4
    const/16 p0, 0x1d

    invoke-virtual {p1, v0, p0}, Ljava/lang/StringBuilder;->setCharAt(IC)V

    :cond_5
    :goto_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_6
    :goto_5
    return-void

    :cond_7
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result v1

    const/16 v2, 0xb

    if-lt v1, v2, :cond_8

    invoke-virtual {p0, v2}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v1

    div-int/lit8 v2, v1, 0x2d

    invoke-static {v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->toAlphaNumericChar(I)C

    move-result v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    rem-int/lit8 v1, v1, 0x2d

    invoke-static {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->toAlphaNumericChar(I)C

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 p2, p2, -0x2

    goto :goto_1

    :cond_8
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0
.end method

.method private static decodeByteSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;ILvUK9P3/rjO3K1/qHTYW2/hokzR9;Ljava/util/Collection;Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LvUK9P3/rjO3K1/qHTYW2/g85cF7;",
            "Ljava/lang/StringBuilder;",
            "I",
            "LvUK9P3/rjO3K1/qHTYW2/hokzR9;",
            "Ljava/util/Collection<",
            "[B>;",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    mul-int/lit8 v0, p2, 0x8

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result v1

    if-gt v0, v1, :cond_3

    new-array v0, p2, [B

    const/4 v1, 0x0

    :goto_1
    if-lt v1, p2, :cond_2

    if-nez p3, :cond_1

    invoke-static {v0, p5}, LvUK9P3/rjO3K1/qHTYW2/uaaz46;->guessEncoding([BLjava/util/Map;)Ljava/lang/String;

    move-result-object p0

    goto :goto_2

    :cond_1
    invoke-virtual {p3}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->name()Ljava/lang/String;

    move-result-object p0

    :goto_2
    :try_start_0
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, v0, p0}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-interface {p4, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void

    :catch_0
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0

    :cond_2
    const/16 v2, 0x8

    invoke-virtual {p0, v2}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v2

    int-to-byte v2, v2

    aput-byte v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0
.end method

.method private static decodeHanziSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    mul-int/lit8 v0, p2, 0xd

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result v1

    if-gt v0, v1, :cond_3

    mul-int/lit8 v0, p2, 0x2

    new-array v0, v0, [B

    const/4 v1, 0x0

    :goto_1
    if-gtz p2, :cond_1

    :try_start_0
    new-instance p0, Ljava/lang/String;

    const-string p2, "GB2312"

    invoke-direct {p0, v0, p2}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0

    :cond_1
    const/16 v2, 0xd

    invoke-virtual {p0, v2}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v2

    div-int/lit8 v3, v2, 0x60

    shl-int/lit8 v3, v3, 0x8

    rem-int/lit8 v2, v2, 0x60

    or-int/2addr v2, v3

    const/16 v3, 0x3bf

    if-ge v2, v3, :cond_2

    const v3, 0xa1a1

    goto :goto_2

    :cond_2
    const v3, 0xa6a1

    :goto_2
    add-int/2addr v2, v3

    shr-int/lit8 v3, v2, 0x8

    and-int/lit16 v3, v3, 0xff

    int-to-byte v3, v3

    aput-byte v3, v0, v1

    add-int/lit8 v3, v1, 0x1

    and-int/lit16 v2, v2, 0xff

    int-to-byte v2, v2

    aput-byte v2, v0, v3

    add-int/lit8 v1, v1, 0x2

    add-int/lit8 p2, p2, -0x1

    goto :goto_1

    :cond_3
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0
.end method

.method private static decodeKanjiSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    mul-int/lit8 v0, p2, 0xd

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result v1

    if-gt v0, v1, :cond_3

    mul-int/lit8 v0, p2, 0x2

    new-array v0, v0, [B

    const/4 v1, 0x0

    :goto_1
    if-gtz p2, :cond_1

    :try_start_0
    new-instance p0, Ljava/lang/String;

    const-string p2, "SJIS"

    invoke-direct {p0, v0, p2}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0

    :cond_1
    const/16 v2, 0xd

    invoke-virtual {p0, v2}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v2

    div-int/lit16 v3, v2, 0xc0

    shl-int/lit8 v3, v3, 0x8

    rem-int/lit16 v2, v2, 0xc0

    or-int/2addr v2, v3

    const/16 v3, 0x1f00

    if-ge v2, v3, :cond_2

    const v3, 0x8140

    goto :goto_2

    :cond_2
    const v3, 0xc140

    :goto_2
    add-int/2addr v2, v3

    shr-int/lit8 v3, v2, 0x8

    int-to-byte v3, v3

    aput-byte v3, v0, v1

    add-int/lit8 v3, v1, 0x1

    int-to-byte v2, v2

    aput-byte v2, v0, v3

    add-int/lit8 v1, v1, 0x2

    add-int/lit8 p2, p2, -0x1

    goto :goto_1

    :cond_3
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0
.end method

.method private static decodeNumericSegment(LvUK9P3/rjO3K1/qHTYW2/g85cF7;Ljava/lang/StringBuilder;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x3

    const/16 v1, 0xa

    if-ge p2, v0, :cond_7

    const/4 v0, 0x2

    if-ne p2, v0, :cond_3

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result p2

    const/4 v0, 0x7

    if-lt p2, v0, :cond_2

    invoke-virtual {p0, v0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result p0

    const/16 p2, 0x64

    if-ge p0, p2, :cond_1

    div-int/lit8 p2, p0, 0xa

    invoke-static {p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->toAlphaNumericChar(I)C

    move-result p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    rem-int/2addr p0, v1

    invoke-static {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->toAlphaNumericChar(I)C

    move-result p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0

    :cond_2
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0

    :cond_3
    const/4 v0, 0x1

    if-ne p2, v0, :cond_6

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result p2

    const/4 v0, 0x4

    if-lt p2, v0, :cond_5

    invoke-virtual {p0, v0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result p0

    if-ge p0, v1, :cond_4

    invoke-static {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->toAlphaNumericChar(I)C

    move-result p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_4
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0

    :cond_5
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0

    :cond_6
    :goto_1
    return-void

    :cond_7
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->available()I

    move-result v0

    if-lt v0, v1, :cond_9

    invoke-virtual {p0, v1}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v0

    const/16 v2, 0x3e8

    if-ge v0, v2, :cond_8

    div-int/lit8 v2, v0, 0x64

    invoke-static {v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->toAlphaNumericChar(I)C

    move-result v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    div-int/lit8 v2, v0, 0xa

    rem-int/2addr v2, v1

    invoke-static {v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->toAlphaNumericChar(I)C

    move-result v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    rem-int/lit8 v0, v0, 0xa

    invoke-static {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->toAlphaNumericChar(I)C

    move-result v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 p2, p2, -0x3

    goto/16 :goto_0

    :cond_8
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0

    :cond_9
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0
.end method

.method private static parseECIValue(LvUK9P3/rjO3K1/qHTYW2/g85cF7;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x8

    invoke-virtual {p0, v0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result v1

    and-int/lit16 v2, v1, 0x80

    if-nez v2, :cond_1

    and-int/lit8 p0, v1, 0x7f

    return p0

    :cond_1
    and-int/lit16 v2, v1, 0xc0

    const/16 v3, 0x80

    if-ne v2, v3, :cond_2

    invoke-virtual {p0, v0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result p0

    and-int/lit8 v1, v1, 0x3f

    shl-int/lit8 v0, v1, 0x8

    or-int/2addr p0, v0

    return p0

    :cond_2
    and-int/lit16 v0, v1, 0xe0

    const/16 v2, 0xc0

    if-ne v0, v2, :cond_3

    const/16 v0, 0x10

    invoke-virtual {p0, v0}, LvUK9P3/rjO3K1/qHTYW2/g85cF7;->readBits(I)I

    move-result p0

    and-int/lit8 v1, v1, 0x1f

    shl-int/lit8 v0, v1, 0x10

    or-int/2addr p0, v0

    return p0

    :cond_3
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0
.end method

.method private static toAlphaNumericChar(I)C
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->ALPHANUMERIC_CHARS:[C

    array-length v1, v0

    if-ge p0, v1, :cond_1

    aget-char p0, v0, p0

    return p0

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0
.end method
