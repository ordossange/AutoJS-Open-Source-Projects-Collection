.class public final LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;
.super Ljava/lang/Object;


# static fields
.field private static synthetic $SWITCH_TABLE$com$zxing$qrcode$decoder$Mode:[I

.field private static final ALPHANUMERIC_TABLE:[I

.field static final DEFAULT_BYTE_MODE_ENCODING:Ljava/lang/String;


# direct methods
.method static synthetic $dRhXB1$vUK9P3$rjO3K1$nSvS64$dTapl3$i7lQm5()[I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->$SWITCH_TABLE$com$zxing$qrcode$decoder$Mode:[I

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
    sput-object v0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->$SWITCH_TABLE$com$zxing$qrcode$decoder$Mode:[I

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 25

    const/4 v1, 0x0

    const-string v0, "Dn7n"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->DEFAULT_BYTE_MODE_ENCODING:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x60

    new-array v0, v0, [I

    const/4 v1, 0x0

    const/4 v2, -0x1

    aput v2, v0, v1

    const/4 v1, 0x1

    aput v2, v0, v1

    const/4 v3, 0x2

    aput v2, v0, v3

    const/4 v4, 0x3

    aput v2, v0, v4

    const/4 v5, 0x4

    aput v2, v0, v5

    const/4 v6, 0x5

    aput v2, v0, v6

    const/4 v7, 0x6

    aput v2, v0, v7

    const/4 v8, 0x7

    aput v2, v0, v8

    const/16 v9, 0x8

    aput v2, v0, v9

    const/16 v10, 0x9

    aput v2, v0, v10

    const/16 v11, 0xa

    aput v2, v0, v11

    const/16 v12, 0xb

    aput v2, v0, v12

    const/16 v13, 0xc

    aput v2, v0, v13

    const/16 v14, 0xd

    aput v2, v0, v14

    const/16 v15, 0xe

    aput v2, v0, v15

    const/16 v16, 0xf

    aput v2, v0, v16

    const/16 v17, 0x10

    aput v2, v0, v17

    const/16 v18, 0x11

    aput v2, v0, v18

    const/16 v19, 0x12

    aput v2, v0, v19

    const/16 v20, 0x13

    aput v2, v0, v20

    const/16 v21, 0x14

    aput v2, v0, v21

    const/16 v22, 0x15

    aput v2, v0, v22

    const/16 v23, 0x16

    aput v2, v0, v23

    const/16 v23, 0x17

    aput v2, v0, v23

    const/16 v23, 0x18

    aput v2, v0, v23

    const/16 v23, 0x19

    aput v2, v0, v23

    const/16 v23, 0x1a

    aput v2, v0, v23

    const/16 v23, 0x1b

    aput v2, v0, v23

    const/16 v23, 0x1c

    aput v2, v0, v23

    const/16 v23, 0x1d

    aput v2, v0, v23

    const/16 v23, 0x1e

    aput v2, v0, v23

    const/16 v23, 0x1f

    aput v2, v0, v23

    const/16 v23, 0x20

    const/16 v24, 0x24

    aput v24, v0, v23

    const/16 v23, 0x21

    aput v2, v0, v23

    const/16 v23, 0x22

    aput v2, v0, v23

    const/16 v23, 0x23

    aput v2, v0, v23

    const/16 v23, 0x24

    const/16 v24, 0x25

    aput v24, v0, v23

    const/16 v23, 0x25

    const/16 v24, 0x26

    aput v24, v0, v23

    const/16 v23, 0x26

    aput v2, v0, v23

    const/16 v23, 0x27

    aput v2, v0, v23

    const/16 v23, 0x28

    aput v2, v0, v23

    const/16 v23, 0x29

    aput v2, v0, v23

    const/16 v23, 0x2a

    const/16 v24, 0x27

    aput v24, v0, v23

    const/16 v23, 0x2b

    const/16 v24, 0x28

    aput v24, v0, v23

    const/16 v23, 0x2c

    aput v2, v0, v23

    const/16 v23, 0x2d

    const/16 v24, 0x29

    aput v24, v0, v23

    const/16 v23, 0x2e

    const/16 v24, 0x2a

    aput v24, v0, v23

    const/16 v23, 0x2f

    const/16 v24, 0x2b

    aput v24, v0, v23

    const/16 v23, 0x31

    aput v1, v0, v23

    const/16 v1, 0x32

    aput v3, v0, v1

    const/16 v1, 0x33

    aput v4, v0, v1

    const/16 v1, 0x34

    aput v5, v0, v1

    const/16 v1, 0x35

    aput v6, v0, v1

    const/16 v1, 0x36

    aput v7, v0, v1

    const/16 v1, 0x37

    aput v8, v0, v1

    const/16 v1, 0x38

    aput v9, v0, v1

    const/16 v1, 0x39

    aput v10, v0, v1

    const/16 v1, 0x3a

    const/16 v3, 0x2c

    aput v3, v0, v1

    const/16 v1, 0x3b

    aput v2, v0, v1

    const/16 v1, 0x3c

    aput v2, v0, v1

    const/16 v1, 0x3d

    aput v2, v0, v1

    const/16 v1, 0x3e

    aput v2, v0, v1

    const/16 v1, 0x3f

    aput v2, v0, v1

    const/16 v1, 0x40

    aput v2, v0, v1

    const/16 v1, 0x41

    aput v11, v0, v1

    const/16 v1, 0x42

    aput v12, v0, v1

    const/16 v1, 0x43

    aput v13, v0, v1

    const/16 v1, 0x44

    aput v14, v0, v1

    const/16 v1, 0x45

    aput v15, v0, v1

    const/16 v1, 0x46

    aput v16, v0, v1

    const/16 v1, 0x47

    aput v17, v0, v1

    const/16 v1, 0x48

    aput v18, v0, v1

    const/16 v1, 0x49

    aput v19, v0, v1

    const/16 v1, 0x4a

    aput v20, v0, v1

    const/16 v1, 0x4b

    aput v21, v0, v1

    const/16 v1, 0x4c

    aput v22, v0, v1

    const/16 v1, 0x4d

    const/16 v3, 0x16

    aput v3, v0, v1

    const/16 v1, 0x4e

    const/16 v3, 0x17

    aput v3, v0, v1

    const/16 v1, 0x4f

    const/16 v3, 0x18

    aput v3, v0, v1

    const/16 v1, 0x50

    const/16 v3, 0x19

    aput v3, v0, v1

    const/16 v1, 0x51

    const/16 v3, 0x1a

    aput v3, v0, v1

    const/16 v1, 0x52

    const/16 v3, 0x1b

    aput v3, v0, v1

    const/16 v1, 0x53

    const/16 v3, 0x1c

    aput v3, v0, v1

    const/16 v1, 0x54

    const/16 v3, 0x1d

    aput v3, v0, v1

    const/16 v1, 0x55

    const/16 v3, 0x1e

    aput v3, v0, v1

    const/16 v1, 0x56

    const/16 v3, 0x1f

    aput v3, v0, v1

    const/16 v1, 0x57

    const/16 v3, 0x20

    aput v3, v0, v1

    const/16 v1, 0x58

    const/16 v3, 0x21

    aput v3, v0, v1

    const/16 v1, 0x59

    const/16 v3, 0x22

    aput v3, v0, v1

    const/16 v1, 0x5a

    const/16 v3, 0x23

    aput v3, v0, v1

    const/16 v1, 0x5b

    aput v2, v0, v1

    const/16 v1, 0x5c

    aput v2, v0, v1

    const/16 v1, 0x5d

    aput v2, v0, v1

    const/16 v1, 0x5e

    aput v2, v0, v1

    const/16 v1, 0x5f

    aput v2, v0, v1

    sput-object v0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->ALPHANUMERIC_TABLE:[I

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

.method static append8BitBytes(Ljava/lang/String;LvUK9P3/rjO3K1/qHTYW2/sZvA89;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    invoke-virtual {p0, p2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    array-length p2, p0

    const/4 v0, 0x0

    :goto_1
    if-lt v0, p2, :cond_1

    return-void

    :cond_1
    aget-byte v1, p0, v0

    const/16 v2, 0x8

    invoke-virtual {p1, v1, v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :catch_0
    move-exception p0

    new-instance p1, LvUK9P3/rjO3K1/wRtqD0;

    invoke-direct {p1, p0}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method

.method static appendAlphanumericBytes(Ljava/lang/CharSequence;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_1
    if-lt v1, v0, :cond_1

    return-void

    :cond_1
    invoke-interface {p0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    invoke-static {v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->getAlphanumericCode(I)I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_4

    add-int/lit8 v4, v1, 0x1

    if-ge v4, v0, :cond_3

    invoke-interface {p0, v4}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v4

    invoke-static {v4}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->getAlphanumericCode(I)I

    move-result v4

    if-eq v4, v3, :cond_2

    mul-int/lit8 v2, v2, 0x2d

    add-int/2addr v2, v4

    const/16 v3, 0xb

    invoke-virtual {p1, v2, v3}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    add-int/lit8 v1, v1, 0x2

    goto :goto_1

    :cond_2
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    invoke-direct {p0}, LvUK9P3/rjO3K1/wRtqD0;-><init>()V

    throw p0

    :cond_3
    const/4 v1, 0x6

    invoke-virtual {p1, v2, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    move v1, v4

    goto :goto_1

    :cond_4
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    invoke-direct {p0}, LvUK9P3/rjO3K1/wRtqD0;-><init>()V

    throw p0
.end method

.method static appendBytes(Ljava/lang/String;LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->$dRhXB1$vUK9P3$rjO3K1$nSvS64$dTapl3$i7lQm5()[I

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_4

    const/4 v1, 0x3

    if-eq v0, v1, :cond_3

    const/4 v1, 0x5

    if-eq v0, v1, :cond_2

    const/4 p3, 0x7

    if-ne v0, p3, :cond_1

    invoke-static {p0, p2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->appendKanjiBytes(Ljava/lang/String;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    goto :goto_1

    :cond_1
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Dn7D"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p0, p2, p3}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->append8BitBytes(Ljava/lang/String;LvUK9P3/rjO3K1/qHTYW2/sZvA89;Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    invoke-static {p0, p2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->appendAlphanumericBytes(Ljava/lang/CharSequence;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    goto :goto_1

    :cond_4
    invoke-static {p0, p2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->appendNumericBytes(Ljava/lang/CharSequence;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    :goto_1
    return-void
.end method

.method private static appendECI(LvUK9P3/rjO3K1/qHTYW2/hokzR9;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ECI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->getBits()I

    move-result v0

    const/4 v1, 0x4

    invoke-virtual {p1, v0, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->getValue()I

    move-result p0

    const/16 v0, 0x8

    invoke-virtual {p1, p0, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    return-void
.end method

.method static appendKanjiBytes(Ljava/lang/String;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    const-string v0, "Shift_JIS"

    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    array-length v0, p0

    const/4 v1, 0x0

    :goto_1
    if-lt v1, v0, :cond_1

    return-void

    :cond_1
    aget-byte v2, p0, v1

    and-int/lit16 v2, v2, 0xff

    add-int/lit8 v3, v1, 0x1

    aget-byte v3, p0, v3

    and-int/lit16 v3, v3, 0xff

    shl-int/lit8 v2, v2, 0x8

    or-int/2addr v2, v3

    const v3, 0x8140

    const/4 v4, -0x1

    if-lt v2, v3, :cond_2

    const v5, 0x9ffc

    if-gt v2, v5, :cond_2

    :goto_2
    sub-int/2addr v2, v3

    goto :goto_3

    :cond_2
    const v3, 0xe040

    if-lt v2, v3, :cond_3

    const v3, 0xebbf

    if-gt v2, v3, :cond_3

    const v3, 0xc140

    goto :goto_2

    :cond_3
    move v2, v4

    :goto_3
    if-eq v2, v4, :cond_4

    shr-int/lit8 v3, v2, 0x8

    mul-int/lit16 v3, v3, 0xc0

    and-int/lit16 v2, v2, 0xff

    add-int/2addr v3, v2

    const/16 v2, 0xd

    invoke-virtual {p1, v3, v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    add-int/lit8 v1, v1, 0x2

    goto :goto_1

    :cond_4
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    const-string p1, "Dn77"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0

    :catch_0
    move-exception p0

    new-instance p1, LvUK9P3/rjO3K1/wRtqD0;

    invoke-direct {p1, p0}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method

.method static appendLengthInfo(ILvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2, p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->getCharacterCountBits(LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)I

    move-result p1

    const/4 p2, 0x1

    shl-int v0, p2, p1

    if-ge p0, v0, :cond_1

    invoke-virtual {p3, p0, p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    return-void

    :cond_1
    new-instance p1, LvUK9P3/rjO3K1/wRtqD0;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p3, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string p0, "Dn78"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    sub-int/2addr v0, p2

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method static appendModeInfo(LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->getBits()I

    move-result p0

    const/4 v0, 0x4

    invoke-virtual {p1, p0, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    return-void
.end method

.method static appendNumericBytes(Ljava/lang/CharSequence;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, 0x0

    :goto_1
    if-lt v1, v0, :cond_1

    return-void

    :cond_1
    invoke-interface {p0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    add-int/lit8 v2, v2, -0x30

    add-int/lit8 v3, v1, 0x2

    if-ge v3, v0, :cond_2

    add-int/lit8 v4, v1, 0x1

    invoke-interface {p0, v4}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v4

    add-int/lit8 v4, v4, -0x30

    invoke-interface {p0, v3}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    add-int/lit8 v3, v3, -0x30

    mul-int/lit8 v2, v2, 0x64

    const/16 v5, 0xa

    mul-int/2addr v4, v5

    add-int/2addr v2, v4

    add-int/2addr v2, v3

    invoke-virtual {p1, v2, v5}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    add-int/lit8 v1, v1, 0x3

    goto :goto_1

    :cond_2
    add-int/lit8 v1, v1, 0x1

    if-ge v1, v0, :cond_3

    invoke-interface {p0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    add-int/lit8 v1, v1, -0x30

    mul-int/lit8 v2, v2, 0xa

    add-int/2addr v2, v1

    const/4 v1, 0x7

    invoke-virtual {p1, v2, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    move v1, v3

    goto :goto_1

    :cond_3
    const/4 v3, 0x4

    invoke-virtual {p1, v2, v3}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    goto :goto_1
.end method

.method private static calculateMaskPenalty(LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/yor0K2;->applyMaskPenaltyRule1(LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)I

    move-result v0

    invoke-static {p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/yor0K2;->applyMaskPenaltyRule2(LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)I

    move-result v1

    add-int/2addr v0, v1

    invoke-static {p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/yor0K2;->applyMaskPenaltyRule3(LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)I

    move-result v1

    add-int/2addr v0, v1

    invoke-static {p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/yor0K2;->applyMaskPenaltyRule4(LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)I

    move-result p0

    add-int/2addr v0, p0

    return v0
.end method

.method private static chooseMaskPattern(LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7fffffff

    const/4 v1, -0x1

    const/4 v2, 0x0

    :goto_1
    const/16 v3, 0x8

    if-lt v2, v3, :cond_1

    return v1

    :cond_1
    invoke-static {p0, p1, p2, v2, p3}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/hi2rW1;->buildMatrix(LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;ILvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)V

    invoke-static {p3}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->calculateMaskPenalty(LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)I

    move-result v3

    if-ge v3, v0, :cond_2

    move v1, v2

    move v0, v3

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1
.end method

.method public static chooseMode(Ljava/lang/String;)LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-static {p0, v0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->chooseMode(Ljava/lang/String;Ljava/lang/String;)LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    move-result-object p0

    return-object p0
.end method

.method private static chooseMode(Ljava/lang/String;Ljava/lang/String;)LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "Dn7e"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->isOnlyDoubleByteKanji(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->KANJI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_1
    const/4 p1, 0x0

    move v0, p1

    move v1, v0

    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-lt p1, v2, :cond_4

    if-eqz v0, :cond_2

    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ALPHANUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_2
    if-eqz v1, :cond_3

    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->NUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_3
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_4
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v3, 0x30

    const/4 v4, 0x1

    if-lt v2, v3, :cond_5

    const/16 v3, 0x39

    if-gt v2, v3, :cond_5

    move v1, v4

    goto :goto_2

    :cond_5
    invoke-static {v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->getAlphanumericCode(I)I

    move-result v0

    const/4 v2, -0x1

    if-eq v0, v2, :cond_6

    move v0, v4

    :goto_2
    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_6
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0
.end method

.method private static chooseVersion(ILvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    :goto_1
    const/16 v1, 0x28

    if-gt v0, v1, :cond_2

    invoke-static {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getVersionForNumber(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object v1

    invoke-static {p0, v1, p1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->nwUHe4(ILvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)Z

    move-result v2

    if-eqz v2, :cond_1

    return-object v1

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    const-string p1, "Dn7m"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static dNfpe6(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-static {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getVersionForNumber(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object v0

    invoke-static {p1, p2, p3, v0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->nQuDL9(LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)I

    move-result v0

    invoke-static {v0, p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->chooseVersion(ILvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object v0

    invoke-static {p1, p2, p3, v0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->nQuDL9(LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)I

    move-result p1

    invoke-static {p1, p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->chooseVersion(ILvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object p0

    return-object p0
.end method

.method public static encode(Ljava/lang/String;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->encode(Ljava/lang/String;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;Ljava/util/Map;)LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;

    move-result-object p0

    return-object p0
.end method

.method public static encode(Ljava/lang/String;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;Ljava/util/Map;)LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/iyFqk4;",
            "*>;)",
            "LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_1

    sget-object v0, LvUK9P3/rjO3K1/iyFqk4;->CHARACTER_SET:LvUK9P3/rjO3K1/iyFqk4;

    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "Dn7I"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v0, :cond_2

    sget-object v2, LvUK9P3/rjO3K1/iyFqk4;->CHARACTER_SET:LvUK9P3/rjO3K1/iyFqk4;

    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_2
    move-object v2, v1

    :goto_2
    invoke-static {p0, v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->chooseMode(Ljava/lang/String;Ljava/lang/String;)LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    move-result-object v3

    new-instance v4, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {v4}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>()V

    sget-object v5, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    if-ne v3, v5, :cond_4

    if-nez v0, :cond_3

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    invoke-static {v2}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->getCharacterSetECIByName(Ljava/lang/String;)LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-static {v0, v4}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->appendECI(LvUK9P3/rjO3K1/qHTYW2/hokzR9;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    :cond_4
    invoke-static {v3, v4}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->appendModeInfo(LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>()V

    invoke-static {p0, v3, v0, v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->appendBytes(Ljava/lang/String;LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;Ljava/lang/String;)V

    if-eqz p2, :cond_6

    sget-object v1, LvUK9P3/rjO3K1/iyFqk4;->QR_VERSION:LvUK9P3/rjO3K1/iyFqk4;

    invoke-interface {p2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    sget-object v1, LvUK9P3/rjO3K1/iyFqk4;->QR_VERSION:LvUK9P3/rjO3K1/iyFqk4;

    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p2

    invoke-static {p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getVersionForNumber(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object p2

    invoke-static {v3, v4, v0, p2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->nQuDL9(LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)I

    move-result v1

    invoke-static {v1, p2, p1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->nwUHe4(ILvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_3

    :cond_5
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    const-string p1, "Dn70"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    invoke-static {p1, v3, v4, v0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->dNfpe6(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object p2

    :goto_3
    new-instance v1, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>()V

    invoke-virtual {v1, v4}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBitArray(LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    sget-object v2, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    if-ne v3, v2, :cond_7

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSizeInBytes()I

    move-result p0

    goto :goto_4

    :cond_7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    :goto_4
    invoke-static {p0, p2, v3, v1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->appendLengthInfo(ILvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    invoke-virtual {v1, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBitArray(LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    invoke-virtual {p2, p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getECBlocksForLevel(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;

    move-result-object p0

    invoke-virtual {p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getTotalCodewords()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->getTotalECCodewords()I

    move-result v2

    sub-int/2addr v0, v2

    invoke-static {v0, v1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->terminateBits(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    invoke-virtual {p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getTotalCodewords()I

    move-result v2

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->getNumBlocks()I

    move-result p0

    invoke-static {v1, v2, v0, p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->interleaveWithECBytes(LvUK9P3/rjO3K1/qHTYW2/sZvA89;III)LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    move-result-object p0

    new-instance v0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;

    invoke-direct {v0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;-><init>()V

    invoke-virtual {v0, p1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setECLevel(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)V

    invoke-virtual {v0, v3}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setMode(LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;)V

    invoke-virtual {v0, p2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setVersion(LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)V

    invoke-virtual {p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getDimensionForVersion()I

    move-result v1

    new-instance v2, LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;

    invoke-direct {v2, v1, v1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;-><init>(II)V

    invoke-static {p0, p1, p2, v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->chooseMaskPattern(LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setMaskPattern(I)V

    invoke-static {p0, p1, p2, v1, v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/hi2rW1;->buildMatrix(LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;ILvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)V

    invoke-virtual {v0, v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setMatrix(LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)V

    return-object v0
.end method

.method public static encode([BLvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>()V

    sget-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    sget-object v2, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->getBits()I

    move-result v2

    const/4 v3, 0x4

    invoke-virtual {v0, v2, v3}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    new-instance v2, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>()V

    array-length v3, p0

    const/4 v4, 0x0

    :goto_1
    if-lt v4, v3, :cond_1

    invoke-static {p1, v1, v0, v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->dNfpe6(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object p0

    new-instance v3, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {v3}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>()V

    invoke-virtual {v3, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBitArray(LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    invoke-virtual {v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSizeInBytes()I

    move-result v0

    invoke-static {v0, p0, v1, v3}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->appendLengthInfo(ILvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    invoke-virtual {v3, v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBitArray(LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    invoke-virtual {p0, p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getECBlocksForLevel(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getTotalCodewords()I

    move-result v2

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->getTotalECCodewords()I

    move-result v4

    sub-int/2addr v2, v4

    invoke-static {v2, v3}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->terminateBits(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getTotalCodewords()I

    move-result v4

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->getNumBlocks()I

    move-result v0

    invoke-static {v3, v4, v2, v0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->interleaveWithECBytes(LvUK9P3/rjO3K1/qHTYW2/sZvA89;III)LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    move-result-object v0

    new-instance v2, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;

    invoke-direct {v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;-><init>()V

    invoke-virtual {v2, p1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setECLevel(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)V

    invoke-virtual {v2, v1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setMode(LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;)V

    invoke-virtual {v2, p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setVersion(LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)V

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getDimensionForVersion()I

    move-result v1

    new-instance v3, LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;

    invoke-direct {v3, v1, v1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;-><init>(II)V

    invoke-static {v0, p1, p0, v3}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->chooseMaskPattern(LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)I

    move-result v1

    invoke-virtual {v2, v1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setMaskPattern(I)V

    invoke-static {v0, p1, p0, v1, v3}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/hi2rW1;->buildMatrix(LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;ILvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)V

    invoke-virtual {v2, v3}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->setMatrix(LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)V

    return-object v2

    :cond_1
    aget-byte v5, p0, v4

    const/16 v6, 0x8

    invoke-virtual {v2, v5, v6}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_1
.end method

.method static generateECBytes([BI)[B
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    add-int v1, v0, p1

    new-array v1, v1, [I

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    if-lt v3, v0, :cond_2

    new-instance p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;

    sget-object v3, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->QR_CODE_FIELD_256:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-direct {p0, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;)V

    invoke-virtual {p0, v1, p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->encode([II)V

    new-array v4, p1, [B

    :goto_2
    if-lt v2, p1, :cond_1

    return-object v4

    :cond_1
    add-int p0, v0, v2

    aget p0, v1, p0

    int-to-byte p0, p0

    aput-byte p0, v4, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_2
    aget-byte v4, p0, v3

    and-int/lit16 v4, v4, 0xff

    aput v4, v1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1
.end method

.method static getAlphanumericCode(I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->ALPHANUMERIC_TABLE:[I

    array-length v1, v0

    if-ge p0, v1, :cond_1

    aget p0, v0, p0

    return p0

    :cond_1
    const/4 p0, -0x1

    return p0
.end method

.method static getNumDataBytesAndNumECBytesForBlockID(IIII[I[I)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ge p3, p2, :cond_5

    rem-int v0, p0, p2

    sub-int v1, p2, v0

    div-int v2, p0, p2

    add-int/lit8 v3, v2, 0x1

    div-int/2addr p1, p2

    add-int/lit8 v4, p1, 0x1

    sub-int/2addr v2, p1

    sub-int/2addr v3, v4

    if-ne v2, v3, :cond_4

    add-int v5, v1, v0

    if-ne p2, v5, :cond_3

    add-int p2, p1, v2

    mul-int/2addr p2, v1

    add-int v5, v4, v3

    mul-int/2addr v5, v0

    add-int/2addr p2, v5

    if-ne p0, p2, :cond_2

    const/4 p0, 0x0

    if-ge p3, v1, :cond_1

    aput p1, p4, p0

    aput v2, p5, p0

    goto :goto_1

    :cond_1
    aput v4, p4, p0

    aput v3, p5, p0

    :goto_1
    return-void

    :cond_2
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    const-string p1, "Dn7L"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    const-string p1, "Dn7t"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    const-string p1, "Dn7x"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    const-string p1, "Dn72"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static interleaveWithECBytes(LvUK9P3/rjO3K1/qHTYW2/sZvA89;III)LvUK9P3/rjO3K1/qHTYW2/sZvA89;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move/from16 v6, p1

    move/from16 v7, p2

    move/from16 v8, p3

    invoke-virtual/range {p0 .. p0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSizeInBytes()I

    move-result v0

    if-ne v0, v7, :cond_a

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9, v8}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v10, 0x0

    move v11, v10

    move v12, v11

    move v13, v12

    move v14, v13

    :goto_1
    if-lt v11, v8, :cond_9

    if-ne v7, v12, :cond_8

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>()V

    move v1, v10

    :goto_2
    const/16 v2, 0x8

    if-lt v1, v13, :cond_5

    move v3, v10

    :goto_3
    if-lt v3, v14, :cond_2

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSizeInBytes()I

    move-result v1

    if-ne v6, v1, :cond_1

    return-object v0

    :cond_1
    new-instance v1, LvUK9P3/rjO3K1/wRtqD0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Dn7T"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "Dn7Y"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSizeInBytes()I

    move-result v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "Dn7E"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-interface {v9}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_3
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_4

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_4
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;->getErrorCorrectionBytes()[B

    move-result-object v1

    array-length v5, v1

    if-ge v3, v5, :cond_3

    aget-byte v1, v1, v3

    invoke-virtual {v0, v1, v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    goto :goto_4

    :cond_5
    invoke-interface {v9}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_6
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_7

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_7
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;

    invoke-virtual {v4}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;->getDataBytes()[B

    move-result-object v4

    array-length v5, v4

    if-ge v1, v5, :cond_6

    aget-byte v4, v4, v1

    invoke-virtual {v0, v4, v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    goto :goto_5

    :cond_8
    new-instance v0, LvUK9P3/rjO3K1/wRtqD0;

    const-string v1, "Dn7A"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_9
    const/4 v0, 0x1

    new-array v15, v0, [I

    new-array v5, v0, [I

    move/from16 v0, p1

    move/from16 v1, p2

    move/from16 v2, p3

    move v3, v11

    move-object v4, v15

    move-object/from16 v16, v5

    invoke-static/range {v0 .. v5}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->getNumDataBytesAndNumECBytesForBlockID(IIII[I[I)V

    aget v0, v15, v10

    new-array v1, v0, [B

    mul-int/lit8 v2, v12, 0x8

    move-object/from16 v3, p0

    invoke-virtual {v3, v2, v1, v10, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->toBytes(I[BII)V

    aget v2, v16, v10

    invoke-static {v1, v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->generateECBytes([BI)[B

    move-result-object v2

    new-instance v4, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;

    invoke-direct {v4, v1, v2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/v1Udy9;-><init>([B[B)V

    invoke-interface {v9, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    invoke-static {v13, v0}, Ljava/lang/Math;->max(II)I

    move-result v13

    array-length v0, v2

    invoke-static {v14, v0}, Ljava/lang/Math;->max(II)I

    move-result v14

    aget v0, v15, v10

    add-int/2addr v12, v0

    add-int/lit8 v11, v11, 0x1

    goto/16 :goto_1

    :cond_a
    new-instance v0, LvUK9P3/rjO3K1/wRtqD0;

    const-string v1, "Dn76"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static isOnlyDoubleByteKanji(Ljava/lang/String;)Z
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    :try_start_0
    const-string v1, "Shift_JIS"

    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    array-length v1, p0

    rem-int/lit8 v2, v1, 0x2

    if-eqz v2, :cond_1

    return v0

    :cond_1
    move v2, v0

    :goto_1
    if-lt v2, v1, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_2
    aget-byte v3, p0, v2

    and-int/lit16 v3, v3, 0xff

    const/16 v4, 0x81

    if-lt v3, v4, :cond_3

    const/16 v4, 0x9f

    if-le v3, v4, :cond_4

    :cond_3
    const/16 v4, 0xe0

    if-lt v3, v4, :cond_5

    const/16 v4, 0xeb

    if-le v3, v4, :cond_4

    goto :goto_2

    :cond_4
    add-int/lit8 v2, v2, 0x2

    goto :goto_1

    :catch_0
    :cond_5
    :goto_2
    return v0
.end method

.method private static nQuDL9(LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/qHTYW2/sZvA89;LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSize()I

    move-result p1

    invoke-virtual {p0, p3}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->getCharacterCountBits(LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)I

    move-result p0

    add-int/2addr p1, p0

    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSize()I

    move-result p0

    add-int/2addr p1, p0

    return p1
.end method

.method private static nwUHe4(ILvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getTotalCodewords()I

    move-result v0

    invoke-virtual {p1, p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getECBlocksForLevel(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->getTotalECCodewords()I

    move-result p1

    sub-int/2addr v0, p1

    add-int/lit8 p0, p0, 0x7

    div-int/lit8 p0, p0, 0x8

    if-lt v0, p0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method static terminateBits(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    mul-int/lit8 v0, p0, 0x8

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSize()I

    move-result v1

    if-gt v1, v0, :cond_8

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    const/4 v3, 0x4

    if-ge v2, v3, :cond_2

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSize()I

    move-result v3

    if-lt v3, v0, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {p1, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBit(Z)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSize()I

    move-result v2

    and-int/lit8 v2, v2, 0x7

    const/16 v3, 0x8

    if-lez v2, :cond_4

    :goto_3
    if-lt v2, v3, :cond_3

    goto :goto_4

    :cond_3
    invoke-virtual {p1, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBit(Z)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_4
    :goto_4
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSizeInBytes()I

    move-result v2

    sub-int/2addr p0, v2

    :goto_5
    if-lt v1, p0, :cond_6

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSize()I

    move-result p0

    if-ne p0, v0, :cond_5

    return-void

    :cond_5
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    const-string p1, "Dn75"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    and-int/lit8 v2, v1, 0x1

    if-nez v2, :cond_7

    const/16 v2, 0xec

    goto :goto_6

    :cond_7
    const/16 v2, 0x11

    :goto_6
    invoke-virtual {p1, v2, v3}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBits(II)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_5

    :cond_8
    new-instance p0, LvUK9P3/rjO3K1/wRtqD0;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Dn79"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSize()I

    move-result p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string v1, "Dn7r"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/wRtqD0;-><init>(Ljava/lang/String;)V

    throw p0
.end method
