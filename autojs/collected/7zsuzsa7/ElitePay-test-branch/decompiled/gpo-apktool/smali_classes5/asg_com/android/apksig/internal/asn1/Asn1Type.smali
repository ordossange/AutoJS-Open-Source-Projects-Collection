.class public final enum Lasg_com/android/apksig/internal/asn1/Asn1Type;
.super Ljava/lang/Enum;
.source "Asn1Type.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lasg_com/android/apksig/internal/asn1/Asn1Type;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum ANY:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum BIT_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum BOOLEAN:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum GENERALIZED_TIME:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum INTEGER:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum OBJECT_IDENTIFIER:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum OCTET_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum SEQUENCE_OF:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum SET_OF:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum UNENCODED_CONTAINER:Lasg_com/android/apksig/internal/asn1/Asn1Type;

.field public static final enum UTC_TIME:Lasg_com/android/apksig/internal/asn1/Asn1Type;


# direct methods
.method private static synthetic $values()[Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .locals 3

    const/16 v0, 0xd

    .line 19
    new-array v0, v0, [Lasg_com/android/apksig/internal/asn1/Asn1Type;

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->ANY:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->INTEGER:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->OBJECT_IDENTIFIER:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->OCTET_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE_OF:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->SET_OF:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/4 v2, 0x7

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->BIT_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/16 v2, 0x8

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->UTC_TIME:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/16 v2, 0x9

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->GENERALIZED_TIME:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/16 v2, 0xa

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->BOOLEAN:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/16 v2, 0xb

    aput-object v1, v0, v2

    sget-object v1, Lasg_com/android/apksig/internal/asn1/Asn1Type;->UNENCODED_CONTAINER:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const/16 v2, 0xc

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 20
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "ANY"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->ANY:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 21
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "CHOICE"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->CHOICE:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 22
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "INTEGER"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->INTEGER:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 23
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "OBJECT_IDENTIFIER"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->OBJECT_IDENTIFIER:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 24
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "OCTET_STRING"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->OCTET_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 25
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "SEQUENCE"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 26
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "SEQUENCE_OF"

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->SEQUENCE_OF:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 27
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "SET_OF"

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->SET_OF:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 28
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "BIT_STRING"

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->BIT_STRING:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 29
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "UTC_TIME"

    const/16 v2, 0x9

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->UTC_TIME:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 30
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "GENERALIZED_TIME"

    const/16 v2, 0xa

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->GENERALIZED_TIME:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 31
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "BOOLEAN"

    const/16 v2, 0xb

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->BOOLEAN:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 34
    new-instance v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    const-string v1, "UNENCODED_CONTAINER"

    const/16 v2, 0xc

    invoke-direct {v0, v1, v2}, Lasg_com/android/apksig/internal/asn1/Asn1Type;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->UNENCODED_CONTAINER:Lasg_com/android/apksig/internal/asn1/Asn1Type;

    .line 19
    invoke-static {}, Lasg_com/android/apksig/internal/asn1/Asn1Type;->$values()[Lasg_com/android/apksig/internal/asn1/Asn1Type;

    move-result-object v0

    sput-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->$VALUES:[Lasg_com/android/apksig/internal/asn1/Asn1Type;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "$enum$name",
            "$enum$ordinal"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 19
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8000
        }
        names = {
            "name"
        }
    .end annotation

    .line 19
    const-class v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lasg_com/android/apksig/internal/asn1/Asn1Type;

    return-object p0
.end method

.method public static values()[Lasg_com/android/apksig/internal/asn1/Asn1Type;
    .locals 1

    .line 19
    sget-object v0, Lasg_com/android/apksig/internal/asn1/Asn1Type;->$VALUES:[Lasg_com/android/apksig/internal/asn1/Asn1Type;

    invoke-virtual {v0}, [Lasg_com/android/apksig/internal/asn1/Asn1Type;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lasg_com/android/apksig/internal/asn1/Asn1Type;

    return-object v0
.end method
